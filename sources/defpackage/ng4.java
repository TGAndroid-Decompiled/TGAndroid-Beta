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
public final class ng4 extends la {
    public final Context d;
    public final qg4 e;

    public ng4(qg4 qg4Var, Context context) {
        this.e = qg4Var;
        this.d = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
        hg4 hg4Var = (hg4) this.e.Q.get(i);
        if (hg4Var == null) {
            return 3;
        }
        return hg4Var.a;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        qg4 qg4Var = this.e;
        ArrayList arrayList = qg4Var.Q;
        hg4 hg4Var = (hg4) arrayList.get(i);
        if (hg4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((hg4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = ub9Var.f;
            View view = ub9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((fpb) view).setText(hg4Var.d);
                                return;
                            case 7:
                                ((kg4) view).e(hg4Var.m, z);
                                return;
                            case 8:
                                zf4 zf4Var = (zf4) view;
                                if (zf4Var.c != z) {
                                    zf4Var.c = z;
                                    zf4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                fg4 fg4Var = (fg4) view;
                                qg4Var.J = fg4Var;
                                fg4Var.e(hm.cloneSpans(qg4Var.x, -1, fg4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                fg4 fg4Var2 = qg4Var.J;
                                if (qg4Var.getUserConfig().p()) {
                                    i7 = qg4Var.F;
                                }
                                fg4Var2.d(i7, false);
                                qg4Var.J.setText(xd6.M0(2131750574, null));
                                return;
                            case 10:
                                j78 j78Var = (j78) view;
                                j78Var.setCloseAsLock(!qg4Var.getUserConfig().p());
                                if (qg4Var.getUserConfig().p()) {
                                    i7 = qg4Var.F;
                                }
                                j78Var.a(i7, false);
                                j78Var.setOnColorClick(new ux1(this, j78Var, (byte) 21));
                                return;
                            case 11:
                                gg4 gg4Var = (gg4) view;
                                qg4Var.K = gg4Var;
                                gg4Var.setText(hg4Var.d);
                                si siVar = gg4Var.r;
                                siVar.setText(hg4Var.e);
                                siVar.setOnClickListener(hg4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    xf4 xf4Var = (xf4) view;
                    boolean z3 = hg4Var.l;
                    ImageView imageView = xf4Var.a;
                    TextView textView = xf4Var.b;
                    if (z3) {
                        i2 = xrb.q7;
                    } else {
                        i2 = xrb.o6;
                    }
                    vsb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = xrb.p7;
                    } else {
                        i3 = xrb.q6;
                    }
                    vsb.X(textView, i3, null);
                    int i8 = hg4Var.k;
                    String str = hg4Var.d;
                    ImageView imageView2 = xf4Var.a;
                    if (!xd6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (xd6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = hl.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = hl.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = xf4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        xf4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (xf4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = hl.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(v43.h).start();
                        } else {
                            if (z2) {
                                f2 = hl.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    xf4Var.d = z;
                    xf4Var.setWillNotDraw(!z);
                    xf4Var.c = i8;
                    return;
                }
                tec tecVar = (tec) view;
                String str2 = hg4Var.i;
                if (str2 != null) {
                    tecVar.d(str2, hg4Var.d, null, z);
                    return;
                }
                long j = hg4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = qg4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = xd6.M0(2131753141, null);
                        } else if (X1.contact) {
                            M02 = xd6.M0(2131750749, null);
                        } else {
                            M02 = xd6.M0(2131750676, null);
                        }
                        tecVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = qg4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (gd2.Y(M03)) {
                        M0 = xd6.M0(2131751947, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = gd2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = xd6.H(',', "Subscribers", i9);
                        } else {
                            M0 = xd6.H(',', "Members", i9);
                        }
                    } else if (!gd2.t0(M03)) {
                        if (gd2.T(M03) && !M03.megagroup) {
                            M0 = xd6.M0(2131752291, null);
                        } else {
                            M0 = xd6.M0(2131748387, null);
                        }
                    } else if (gd2.T(M03) && !M03.megagroup) {
                        M0 = xd6.M0(2131752280, null);
                    } else {
                        M0 = xd6.M0(2131748384, null);
                    }
                    tecVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            oh5 oh5Var = (oh5) view;
            boolean z4 = hg4Var.f;
            String str3 = hg4Var.d;
            if (z4) {
                oh5Var.setText(qg4.D0(0, str3, false));
            } else {
                oh5Var.setText(str3);
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        int i2;
        tec tecVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        trb trbVar2;
        trb trbVar3;
        Context context = this.d;
        qg4 qg4Var = this.e;
        switch (i) {
            case 0:
                view = new oh5(context, 22);
                tecVar = view;
                break;
            case 1:
                tec tecVar2 = new tec(context, 6, 0, false);
                tecVar2.setSelfAsSavedMessages(true);
                tecVar = tecVar2;
                break;
            case 2:
                String M0 = xd6.M0(2131750689, null);
                trbVar = ((e) qg4Var).resourceProvider;
                ?? cu3Var = new cu3(this.d, (rqa) qg4Var.fragmentView, M0, false, 12, trbVar);
                qg4Var.L = cu3Var;
                cu3Var.r = false;
                cu3Var.s = true;
                zt3 zt3Var = cu3Var.b;
                zt3Var.getEditText().setEmojiColor(Integer.valueOf(qg4Var.getThemedColor(xrb.Fi)));
                zt3Var.setEmojiViewCacheType(25);
                zt3Var.setText(qg4Var.x);
                i2 = ((e) qg4Var).currentAccount;
                wl.r(i2, qg4Var.y);
                lu3 editText = zt3Var.getEditText();
                editText.addTextChangedListener(new gi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(hl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                zt3Var.getEditText().setImeOptions(268435462);
                tecVar = cu3Var;
                break;
            case 3:
                tecVar = new kga(context, (jl9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (xd6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, rwe.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (xd6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (xd6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = xd6.a0;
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
                frameLayout.addView(textView, rwe.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                tecVar = frameLayout;
                break;
            case 5:
                zc zcVar = new zc(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                zcVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                zcVar.addView((View) imageView2, rwe.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new yh3(zcVar, (byte) 13));
                view = zcVar;
                tecVar = view;
                break;
            case 6:
            default:
                tecVar = new fpb(context);
                break;
            case 7:
                i5 = ((e) qg4Var).currentAccount;
                tecVar = new mg4(this, this.d, qg4Var, i5, qg4Var.r.a);
                break;
            case 8:
                tecVar = new zf4(context);
                break;
            case 9:
                tecVar = new fg4(qg4Var, context);
                break;
            case 10:
                Activity parentActivity = qg4Var.getParentActivity();
                i6 = ((e) qg4Var).currentAccount;
                trbVar2 = ((e) qg4Var).resourceProvider;
                tecVar = new j78(2, i6, trbVar2, parentActivity);
                break;
            case 11:
                trbVar3 = ((e) qg4Var).resourceProvider;
                tecVar = new gg4(context, trbVar3);
                break;
        }
        return new ub9(tecVar);
    }

    @Override
    public final void y(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 2 && i == 9) {
            qg4 qg4Var = this.e;
            ((fg4) ub9Var.a).e(hm.cloneSpans(qg4Var.x, -1, qg4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(ub9 ub9Var) {
        if (ub9Var.f == 2) {
            cu3 cu3Var = (cu3) ub9Var.a;
            cu3Var.b.k(true);
            cu3Var.b.d();
        }
    }
}
