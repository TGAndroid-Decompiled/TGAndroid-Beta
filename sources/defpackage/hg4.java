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
public final class hg4 extends ka {
    public final Context d;
    public final kg4 e;

    public hg4(kg4 kg4Var, Context context) {
        this.e = kg4Var;
        this.d = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        bg4 bg4Var = (bg4) this.e.Q.get(i);
        if (bg4Var == null) {
            return 3;
        }
        return bg4Var.a;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        kg4 kg4Var = this.e;
        ArrayList arrayList = kg4Var.Q;
        bg4 bg4Var = (bg4) arrayList.get(i);
        if (bg4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((bg4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = na9Var.f;
            View view = na9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((xnb) view).setText(bg4Var.d);
                                return;
                            case 7:
                                ((eg4) view).e(bg4Var.m, z);
                                return;
                            case 8:
                                tf4 tf4Var = (tf4) view;
                                if (tf4Var.c != z) {
                                    tf4Var.c = z;
                                    tf4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                zf4 zf4Var = (zf4) view;
                                kg4Var.J = zf4Var;
                                zf4Var.e(gm.cloneSpans(kg4Var.x, -1, zf4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                zf4 zf4Var2 = kg4Var.J;
                                if (kg4Var.getUserConfig().p()) {
                                    i7 = kg4Var.F;
                                }
                                zf4Var2.d(i7, false);
                                kg4Var.J.setText(sc6.M0(2131750574, null));
                                return;
                            case 10:
                                c68 c68Var = (c68) view;
                                c68Var.setCloseAsLock(!kg4Var.getUserConfig().p());
                                if (kg4Var.getUserConfig().p()) {
                                    i7 = kg4Var.F;
                                }
                                c68Var.a(i7, false);
                                c68Var.setOnColorClick(new ux1(this, c68Var, (byte) 21));
                                return;
                            case 11:
                                ag4 ag4Var = (ag4) view;
                                kg4Var.K = ag4Var;
                                ag4Var.setText(bg4Var.d);
                                ri riVar = ag4Var.r;
                                riVar.setText(bg4Var.e);
                                riVar.setOnClickListener(bg4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    rf4 rf4Var = (rf4) view;
                    boolean z3 = bg4Var.l;
                    ImageView imageView = rf4Var.a;
                    TextView textView = rf4Var.b;
                    if (z3) {
                        i2 = pqb.q7;
                    } else {
                        i2 = pqb.o6;
                    }
                    nrb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = pqb.p7;
                    } else {
                        i3 = pqb.q6;
                    }
                    nrb.X(textView, i3, null);
                    int i8 = bg4Var.k;
                    String str = bg4Var.d;
                    ImageView imageView2 = rf4Var.a;
                    if (!sc6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (sc6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = gl.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = gl.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = rf4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        rf4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (rf4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = gl.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(t43.h).start();
                        } else {
                            if (z2) {
                                f2 = gl.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    rf4Var.d = z;
                    rf4Var.setWillNotDraw(!z);
                    rf4Var.c = i8;
                    return;
                }
                mdc mdcVar = (mdc) view;
                String str2 = bg4Var.i;
                if (str2 != null) {
                    mdcVar.d(str2, bg4Var.d, null, z);
                    return;
                }
                long j = bg4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = kg4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = sc6.M0(2131753141, null);
                        } else if (X1.contact) {
                            M02 = sc6.M0(2131750749, null);
                        } else {
                            M02 = sc6.M0(2131750676, null);
                        }
                        mdcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = kg4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (fd2.Y(M03)) {
                        M0 = sc6.M0(2131751947, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = fd2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = sc6.H(',', "Subscribers", i9);
                        } else {
                            M0 = sc6.H(',', "Members", i9);
                        }
                    } else if (!fd2.t0(M03)) {
                        if (fd2.T(M03) && !M03.megagroup) {
                            M0 = sc6.M0(2131752291, null);
                        } else {
                            M0 = sc6.M0(2131748387, null);
                        }
                    } else if (fd2.T(M03) && !M03.megagroup) {
                        M0 = sc6.M0(2131752280, null);
                    } else {
                        M0 = sc6.M0(2131748384, null);
                    }
                    mdcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            kg5 kg5Var = (kg5) view;
            boolean z4 = bg4Var.f;
            String str3 = bg4Var.d;
            if (z4) {
                kg5Var.setText(kg4.D0(0, str3, false));
            } else {
                kg5Var.setText(str3);
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar;
        int i2;
        mdc mdcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        kqb kqbVar2;
        kqb kqbVar3;
        Context context = this.d;
        kg4 kg4Var = this.e;
        switch (i) {
            case 0:
                view = new kg5(context, 22);
                mdcVar = view;
                break;
            case 1:
                mdc mdcVar2 = new mdc(context, 6, 0, false);
                mdcVar2.setSelfAsSavedMessages(true);
                mdcVar = mdcVar2;
                break;
            case 2:
                String M0 = sc6.M0(2131750689, null);
                kqbVar = ((e) kg4Var).resourceProvider;
                ?? yt3Var = new yt3(this.d, (jpa) kg4Var.fragmentView, M0, false, 12, kqbVar);
                kg4Var.L = yt3Var;
                yt3Var.r = false;
                yt3Var.s = true;
                vt3 vt3Var = yt3Var.b;
                vt3Var.getEditText().setEmojiColor(Integer.valueOf(kg4Var.getThemedColor(pqb.Fi)));
                vt3Var.setEmojiViewCacheType(25);
                vt3Var.setText(kg4Var.x);
                i2 = ((e) kg4Var).currentAccount;
                vl.r(i2, kg4Var.y);
                hu3 editText = vt3Var.getEditText();
                editText.addTextChangedListener(new fi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(gl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                vt3Var.getEditText().setImeOptions(268435462);
                mdcVar = yt3Var;
                break;
            case 3:
                mdcVar = new efa(context, (ck9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (sc6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, que.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (sc6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (sc6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = sc6.a0;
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
                frameLayout.addView(textView, que.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                mdcVar = frameLayout;
                break;
            case 5:
                yc ycVar = new yc(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                ycVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                ycVar.addView((View) imageView2, que.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vh3(ycVar, (byte) 13));
                view = ycVar;
                mdcVar = view;
                break;
            case 6:
            default:
                mdcVar = new xnb(context);
                break;
            case 7:
                i5 = ((e) kg4Var).currentAccount;
                mdcVar = new gg4(this, this.d, kg4Var, i5, kg4Var.r.a);
                break;
            case 8:
                mdcVar = new tf4(context);
                break;
            case 9:
                mdcVar = new zf4(kg4Var, context);
                break;
            case 10:
                Activity parentActivity = kg4Var.getParentActivity();
                i6 = ((e) kg4Var).currentAccount;
                kqbVar2 = ((e) kg4Var).resourceProvider;
                mdcVar = new c68(2, i6, kqbVar2, parentActivity);
                break;
            case 11:
                kqbVar3 = ((e) kg4Var).resourceProvider;
                mdcVar = new ag4(context, kqbVar3);
                break;
        }
        return new na9(mdcVar);
    }

    @Override
    public final void y(na9 na9Var) {
        int i = na9Var.f;
        if (i != 2 && i == 9) {
            kg4 kg4Var = this.e;
            ((zf4) na9Var.a).e(gm.cloneSpans(kg4Var.x, -1, kg4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(na9 na9Var) {
        if (na9Var.f == 2) {
            yt3 yt3Var = (yt3) na9Var.a;
            yt3Var.b.k(true);
            yt3Var.b.d();
        }
    }
}
