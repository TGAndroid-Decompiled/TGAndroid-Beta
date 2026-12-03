package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ei4 extends la {
    public final Context d;
    public final hi4 e;

    public ei4(hi4 hi4Var, Context context) {
        this.e = hi4Var;
        this.d = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 3 && i != 0 && i != 2 && i != 5 && i != 9 && i != 11) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.Q.size();
    }

    @Override
    public final int d(int i) {
        xh4 xh4Var = (xh4) this.e.Q.get(i);
        if (xh4Var == null) {
            return 3;
        }
        return xh4Var.a;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        hi4 hi4Var = this.e;
        ArrayList arrayList = hi4Var.Q;
        xh4 xh4Var = (xh4) arrayList.get(i);
        if (xh4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((xh4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = pd9Var.f;
            View view = pd9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((grb) view).setText(xh4Var.d);
                                return;
                            case 7:
                                ((bi4) view).e(xh4Var.m, z);
                                return;
                            case 8:
                                oh4 oh4Var = (oh4) view;
                                if (oh4Var.c != z) {
                                    oh4Var.c = z;
                                    oh4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                vh4 vh4Var = (vh4) view;
                                hi4Var.J = vh4Var;
                                vh4Var.e(pm.cloneSpans(hi4Var.x, -1, vh4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                vh4 vh4Var2 = hi4Var.J;
                                if (hi4Var.getUserConfig().p()) {
                                    i7 = hi4Var.F;
                                }
                                vh4Var2.d(i7, false);
                                hi4Var.J.setText(qf6.M0(2131750574, null));
                                return;
                            case 10:
                                d98 d98Var = (d98) view;
                                d98Var.setCloseAsLock(!hi4Var.getUserConfig().p());
                                if (hi4Var.getUserConfig().p()) {
                                    i7 = hi4Var.F;
                                }
                                d98Var.a(i7, false);
                                d98Var.setOnColorClick(new uy1(this, d98Var, (byte) 21));
                                return;
                            case 11:
                                wh4 wh4Var = (wh4) view;
                                hi4Var.K = wh4Var;
                                wh4Var.setText(xh4Var.d);
                                aj ajVar = wh4Var.r;
                                ajVar.setText(xh4Var.e);
                                ajVar.setOnClickListener(xh4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    mh4 mh4Var = (mh4) view;
                    boolean z3 = xh4Var.l;
                    ImageView imageView = mh4Var.a;
                    TextView textView = mh4Var.b;
                    if (z3) {
                        i2 = wtb.q7;
                    } else {
                        i2 = wtb.o6;
                    }
                    uub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = wtb.p7;
                    } else {
                        i3 = wtb.q6;
                    }
                    uub.X(textView, i3, null);
                    int i8 = xh4Var.k;
                    String str = xh4Var.d;
                    ImageView imageView2 = mh4Var.a;
                    if (!qf6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (qf6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = pl.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = pl.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = mh4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        mh4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (mh4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = pl.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(k63.h).start();
                        } else {
                            if (z2) {
                                f2 = pl.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    mh4Var.d = z;
                    mh4Var.setWillNotDraw(!z);
                    mh4Var.c = i8;
                    return;
                }
                vgc vgcVar = (vgc) view;
                String str2 = xh4Var.i;
                if (str2 != null) {
                    vgcVar.d(str2, xh4Var.d, null, z);
                    return;
                }
                long j = xh4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = hi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = qf6.M0(2131753141, null);
                        } else if (X1.contact) {
                            M02 = qf6.M0(2131750749, null);
                        } else {
                            M02 = qf6.M0(2131750676, null);
                        }
                        vgcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = hi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (oe2.Y(M03)) {
                        M0 = qf6.M0(2131751947, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = oe2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = qf6.H(',', "Subscribers", i9);
                        } else {
                            M0 = qf6.H(',', "Members", i9);
                        }
                    } else if (!oe2.t0(M03)) {
                        if (oe2.T(M03) && !M03.megagroup) {
                            M0 = qf6.M0(2131752291, null);
                        } else {
                            M0 = qf6.M0(2131748384, null);
                        }
                    } else if (oe2.T(M03) && !M03.megagroup) {
                        M0 = qf6.M0(2131752280, null);
                    } else {
                        M0 = qf6.M0(2131748381, null);
                    }
                    vgcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            hj5 hj5Var = (hj5) view;
            boolean z4 = xh4Var.f;
            String str3 = xh4Var.d;
            if (z4) {
                hj5Var.setText(hi4.E0(0, str3, false));
            } else {
                hj5Var.setText(str3);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        int i2;
        vgc vgcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        stb stbVar2;
        stb stbVar3;
        Context context = this.d;
        hi4 hi4Var = this.e;
        switch (i) {
            case 0:
                view = new hj5(context, 22);
                vgcVar = view;
                break;
            case 1:
                vgc vgcVar2 = new vgc(context, 6, 0, false);
                vgcVar2.setSelfAsSavedMessages(true);
                vgcVar = vgcVar2;
                break;
            case 2:
                String M0 = qf6.M0(2131750689, null);
                stbVar = ((e) hi4Var).resourceProvider;
                ?? rv3Var = new rv3(this.d, (psa) hi4Var.fragmentView, M0, false, 12, stbVar);
                hi4Var.L = rv3Var;
                rv3Var.r = false;
                rv3Var.s = true;
                ov3 ov3Var = rv3Var.b;
                ov3Var.getEditText().setEmojiColor(Integer.valueOf(hi4Var.getThemedColor(wtb.Fi)));
                ov3Var.setEmojiViewCacheType(25);
                ov3Var.setText(hi4Var.x);
                i2 = ((e) hi4Var).currentAccount;
                em.r(i2, hi4Var.y);
                aw3 editText = ov3Var.getEditText();
                editText.addTextChangedListener(new oi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(pl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                ov3Var.getEditText().setImeOptions(268435462);
                vgcVar = rv3Var;
                break;
            case 3:
                vgcVar = new fia(context, (ep9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (qf6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, sye.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (qf6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (qf6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = qf6.a0;
                if (z) {
                    f = 0.0f;
                } else {
                    f = 72.0f;
                }
                if (z) {
                    f2 = 72.0f;
                } else {
                    f2 = 0.0f;
                }
                frameLayout.addView(textView, sye.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                vgcVar = frameLayout;
                break;
            case 5:
                hd hdVar = new hd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                hdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                hdVar.addView((View) imageView2, sye.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new lj3(hdVar, (byte) 13));
                view = hdVar;
                vgcVar = view;
                break;
            case 6:
            default:
                vgcVar = new grb(context);
                break;
            case 7:
                i5 = ((e) hi4Var).currentAccount;
                vgcVar = new di4(this, this.d, hi4Var, i5, hi4Var.r.a);
                break;
            case 8:
                vgcVar = new oh4(context);
                break;
            case 9:
                vgcVar = new vh4(hi4Var, context);
                break;
            case 10:
                Activity parentActivity = hi4Var.getParentActivity();
                i6 = ((e) hi4Var).currentAccount;
                stbVar2 = ((e) hi4Var).resourceProvider;
                vgcVar = new d98(2, i6, stbVar2, parentActivity);
                break;
            case 11:
                stbVar3 = ((e) hi4Var).resourceProvider;
                vgcVar = new wh4(context, stbVar3);
                break;
        }
        return new pd9(vgcVar);
    }

    @Override
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 2 && i == 9) {
            hi4 hi4Var = this.e;
            ((vh4) pd9Var.a).e(pm.cloneSpans(hi4Var.x, -1, hi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            rv3 rv3Var = (rv3) pd9Var.a;
            rv3Var.b.m(true);
            rv3Var.b.l();
        }
    }
}
