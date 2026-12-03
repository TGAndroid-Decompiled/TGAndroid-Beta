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
public final class di4 extends la {
    public final Context d;
    public final gi4 e;

    public di4(gi4 gi4Var, Context context) {
        this.e = gi4Var;
        this.d = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
        wh4 wh4Var = (wh4) this.e.Q.get(i);
        if (wh4Var == null) {
            return 3;
        }
        return wh4Var.a;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        gi4 gi4Var = this.e;
        ArrayList arrayList = gi4Var.Q;
        wh4 wh4Var = (wh4) arrayList.get(i);
        if (wh4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((wh4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = od9Var.f;
            View view = od9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((frb) view).setText(wh4Var.d);
                                return;
                            case 7:
                                ((ai4) view).e(wh4Var.m, z);
                                return;
                            case 8:
                                nh4 nh4Var = (nh4) view;
                                if (nh4Var.c != z) {
                                    nh4Var.c = z;
                                    nh4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                uh4 uh4Var = (uh4) view;
                                gi4Var.J = uh4Var;
                                uh4Var.e(om.cloneSpans(gi4Var.x, -1, uh4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                uh4 uh4Var2 = gi4Var.J;
                                if (gi4Var.getUserConfig().p()) {
                                    i7 = gi4Var.F;
                                }
                                uh4Var2.d(i7, false);
                                gi4Var.J.setText(of6.M0(2131750574, null));
                                return;
                            case 10:
                                c98 c98Var = (c98) view;
                                c98Var.setCloseAsLock(!gi4Var.getUserConfig().p());
                                if (gi4Var.getUserConfig().p()) {
                                    i7 = gi4Var.F;
                                }
                                c98Var.a(i7, false);
                                c98Var.setOnColorClick(new ty1(this, c98Var, (byte) 21));
                                return;
                            case 11:
                                vh4 vh4Var = (vh4) view;
                                gi4Var.K = vh4Var;
                                vh4Var.setText(wh4Var.d);
                                zi ziVar = vh4Var.r;
                                ziVar.setText(wh4Var.e);
                                ziVar.setOnClickListener(wh4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    lh4 lh4Var = (lh4) view;
                    boolean z3 = wh4Var.l;
                    ImageView imageView = lh4Var.a;
                    TextView textView = lh4Var.b;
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
                    int i8 = wh4Var.k;
                    String str = wh4Var.d;
                    ImageView imageView2 = lh4Var.a;
                    if (!of6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (of6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = ol.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = ol.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = lh4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        lh4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (lh4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = ol.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(j63.h).start();
                        } else {
                            if (z2) {
                                f2 = ol.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    lh4Var.d = z;
                    lh4Var.setWillNotDraw(!z);
                    lh4Var.c = i8;
                    return;
                }
                ugc ugcVar = (ugc) view;
                String str2 = wh4Var.i;
                if (str2 != null) {
                    ugcVar.d(str2, wh4Var.d, null, z);
                    return;
                }
                long j = wh4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = gi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = of6.M0(2131753141, null);
                        } else if (X1.contact) {
                            M02 = of6.M0(2131750749, null);
                        } else {
                            M02 = of6.M0(2131750676, null);
                        }
                        ugcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = gi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (ne2.Y(M03)) {
                        M0 = of6.M0(2131751947, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = ne2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = of6.H(',', "Subscribers", i9);
                        } else {
                            M0 = of6.H(',', "Members", i9);
                        }
                    } else if (!ne2.t0(M03)) {
                        if (ne2.T(M03) && !M03.megagroup) {
                            M0 = of6.M0(2131752291, null);
                        } else {
                            M0 = of6.M0(2131748384, null);
                        }
                    } else if (ne2.T(M03) && !M03.megagroup) {
                        M0 = of6.M0(2131752280, null);
                    } else {
                        M0 = of6.M0(2131748381, null);
                    }
                    ugcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            fj5 fj5Var = (fj5) view;
            boolean z4 = wh4Var.f;
            String str3 = wh4Var.d;
            if (z4) {
                fj5Var.setText(gi4.E0(0, str3, false));
            } else {
                fj5Var.setText(str3);
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        rtb rtbVar;
        int i2;
        ugc ugcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        rtb rtbVar2;
        rtb rtbVar3;
        Context context = this.d;
        gi4 gi4Var = this.e;
        switch (i) {
            case 0:
                view = new fj5(context, 22);
                ugcVar = view;
                break;
            case 1:
                ugc ugcVar2 = new ugc(context, 6, 0, false);
                ugcVar2.setSelfAsSavedMessages(true);
                ugcVar = ugcVar2;
                break;
            case 2:
                String M0 = of6.M0(2131750689, null);
                rtbVar = ((e) gi4Var).resourceProvider;
                ?? qv3Var = new qv3(this.d, (osa) gi4Var.fragmentView, M0, false, 12, rtbVar);
                gi4Var.L = qv3Var;
                qv3Var.r = false;
                qv3Var.s = true;
                nv3 nv3Var = qv3Var.b;
                nv3Var.getEditText().setEmojiColor(Integer.valueOf(gi4Var.getThemedColor(wtb.Fi)));
                nv3Var.setEmojiViewCacheType(25);
                nv3Var.setText(gi4Var.x);
                i2 = ((e) gi4Var).currentAccount;
                dm.r(i2, gi4Var.y);
                zv3 editText = nv3Var.getEditText();
                editText.addTextChangedListener(new ni());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(ol.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                nv3Var.getEditText().setImeOptions(268435462);
                ugcVar = qv3Var;
                break;
            case 3:
                ugcVar = new eia(context, (cn9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (of6.a0) {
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
                if (of6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (of6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = of6.a0;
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
                ugcVar = frameLayout;
                break;
            case 5:
                gd gdVar = new gd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                gdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                gdVar.addView((View) imageView2, sye.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new kj3(gdVar, (byte) 13));
                view = gdVar;
                ugcVar = view;
                break;
            case 6:
            default:
                ugcVar = new frb(context);
                break;
            case 7:
                i5 = ((e) gi4Var).currentAccount;
                ugcVar = new ci4(this, this.d, gi4Var, i5, gi4Var.r.a);
                break;
            case 8:
                ugcVar = new nh4(context);
                break;
            case 9:
                ugcVar = new uh4(gi4Var, context);
                break;
            case 10:
                Activity parentActivity = gi4Var.getParentActivity();
                i6 = ((e) gi4Var).currentAccount;
                rtbVar2 = ((e) gi4Var).resourceProvider;
                ugcVar = new c98(2, i6, rtbVar2, parentActivity);
                break;
            case 11:
                rtbVar3 = ((e) gi4Var).resourceProvider;
                ugcVar = new vh4(context, rtbVar3);
                break;
        }
        return new od9(ugcVar);
    }

    @Override
    public final void y(od9 od9Var) {
        int i = od9Var.f;
        if (i != 2 && i == 9) {
            gi4 gi4Var = this.e;
            ((uh4) od9Var.a).e(om.cloneSpans(gi4Var.x, -1, gi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(od9 od9Var) {
        if (od9Var.f == 2) {
            qv3 qv3Var = (qv3) od9Var.a;
            qv3Var.b.m(true);
            qv3Var.b.l();
        }
    }
}
