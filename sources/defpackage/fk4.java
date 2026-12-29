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
import org.telegram.ui.ActionBar.e;
public final class fk4 extends ma {
    public final Context d;
    public final ik4 e;

    public fk4(ik4 ik4Var, Context context) {
        this.e = ik4Var;
        this.d = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 3 && i != 0 && i != 2 && i != 5 && i != 9 && i != 11) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.T.size();
    }

    @Override
    public final int d(int i) {
        ak4 ak4Var = (ak4) this.e.T.get(i);
        if (ak4Var == null) {
            return 3;
        }
        return ak4Var.a;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        ik4 ik4Var = this.e;
        ArrayList arrayList = ik4Var.T;
        ak4 ak4Var = (ak4) arrayList.get(i);
        if (ak4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((ak4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = ci9Var.f;
            View view = ci9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((fje) view).setText(ak4Var.d);
                                return;
                            case 7:
                                ((ck4) view).e(ak4Var.m, z);
                                return;
                            case 8:
                                sj4 sj4Var = (sj4) view;
                                if (sj4Var.c != z) {
                                    sj4Var.c = z;
                                    sj4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                yj4 yj4Var = (yj4) view;
                                ik4Var.M = yj4Var;
                                yj4Var.e(nn.cloneSpans(ik4Var.x, -1, yj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                yj4 yj4Var2 = ik4Var.M;
                                if (ik4Var.getUserConfig().p()) {
                                    i7 = ik4Var.I;
                                }
                                yj4Var2.d(i7, false);
                                ik4Var.M.setText(fj6.M0(2131750540, null));
                                return;
                            case 10:
                                ie8 ie8Var = (ie8) view;
                                ie8Var.setCloseAsLock(!ik4Var.getUserConfig().p());
                                if (ik4Var.getUserConfig().p()) {
                                    i7 = ik4Var.I;
                                }
                                ie8Var.a(i7, false);
                                ie8Var.setOnColorClick(new ox1(this, ie8Var, (byte) 23));
                                return;
                            case 11:
                                zj4 zj4Var = (zj4) view;
                                ik4Var.N = zj4Var;
                                zj4Var.setText(ak4Var.d);
                                ck ckVar = zj4Var.r;
                                ckVar.setText(ak4Var.e);
                                ckVar.setOnClickListener(ak4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    qj4 qj4Var = (qj4) view;
                    boolean z3 = ak4Var.l;
                    ImageView imageView = qj4Var.a;
                    TextView textView = qj4Var.b;
                    if (z3) {
                        i2 = yle.k7;
                    } else {
                        i2 = yle.i6;
                    }
                    ane.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = yle.j7;
                    } else {
                        i3 = yle.k6;
                    }
                    ane.X(textView, i3, null);
                    int i8 = ak4Var.k;
                    String str = ak4Var.d;
                    ImageView imageView2 = qj4Var.a;
                    if (!fj6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (fj6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = nm.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = nm.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = qj4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        qj4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (qj4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = nm.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(i63.h).start();
                        } else {
                            if (z2) {
                                f2 = nm.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    qj4Var.d = z;
                    qj4Var.setWillNotDraw(!z);
                    qj4Var.c = i8;
                    return;
                }
                q9f q9fVar = (q9f) view;
                String str2 = ak4Var.i;
                if (str2 != null) {
                    q9fVar.e(str2, ak4Var.d, null, z);
                    return;
                }
                long j = ak4Var.h;
                if (j > 0) {
                    k2d b2 = ik4Var.getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        if (b2.bot) {
                            M02 = fj6.M0(2131753111, null);
                        } else if (b2.contact) {
                            M02 = fj6.M0(2131750715, null);
                        } else {
                            M02 = fj6.M0(2131750642, null);
                        }
                        q9fVar.e(b2, null, M02, z);
                        return;
                    }
                    return;
                }
                bxb O0 = ik4Var.getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    if (qe2.Y(O0)) {
                        M0 = fj6.M0(2131751913, null);
                    } else if (O0.participants_count != 0) {
                        boolean V = qe2.V(O0);
                        int i9 = O0.participants_count;
                        if (V) {
                            M0 = fj6.H(',', "Subscribers", i9);
                        } else {
                            M0 = fj6.H(',', "Members", i9);
                        }
                    } else if (!qe2.t0(O0)) {
                        if (qe2.T(O0) && !O0.megagroup) {
                            M0 = fj6.M0(2131752258, null);
                        } else {
                            M0 = fj6.M0(2131748247, null);
                        }
                    } else if (qe2.T(O0) && !O0.megagroup) {
                        M0 = fj6.M0(2131752247, null);
                    } else {
                        M0 = fj6.M0(2131748244, null);
                    }
                    q9fVar.e(O0, null, M0, z);
                    return;
                }
                return;
            }
            bm5 bm5Var = (bm5) view;
            boolean z4 = ak4Var.f;
            String str3 = ak4Var.d;
            if (z4) {
                bm5Var.setText(ik4.M0(0, str3, false));
            } else {
                bm5Var.setText(str3);
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        int i2;
        q9f q9fVar;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        ule uleVar2;
        ule uleVar3;
        Context context = this.d;
        ik4 ik4Var = this.e;
        switch (i) {
            case 0:
                q9fVar = new bm5(context, 22);
                break;
            case 1:
                q9f q9fVar2 = new q9f(context, 6, 0, false);
                q9fVar2.setSelfAsSavedMessages(true);
                q9fVar = q9fVar2;
                break;
            case 2:
                String M0 = fj6.M0(2131750655, null);
                uleVar = ((e) ik4Var).resourceProvider;
                ?? ex3Var = new ex3(this.d, (uwa) ik4Var.fragmentView, M0, false, 12, uleVar);
                ik4Var.O = ex3Var;
                ex3Var.r = false;
                ex3Var.s = true;
                bx3 bx3Var = ex3Var.b;
                bx3Var.getEditText().setEmojiColor(Integer.valueOf(ik4Var.getThemedColor(yle.xi)));
                bx3Var.setEmojiViewCacheType(25);
                bx3Var.setText(ik4Var.x);
                i2 = ((e) ik4Var).currentAccount;
                cn.r(i2, ik4Var.y);
                ox3 editText = bx3Var.getEditText();
                editText.addTextChangedListener(new rj());
                editText.addTextChangedListener(new u(this, (byte) 27));
                editText.setPadding(nm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                bx3Var.getEditText().setImeOptions(268435462);
                q9fVar = ex3Var;
                break;
            case 3:
                q9fVar = new tma(context, (y69) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (fj6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, euh.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (fj6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (fj6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = fj6.a0;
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
                frameLayout.addView(textView, euh.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                q9fVar = frameLayout;
                break;
            case 5:
                ie ieVar = new ie(context, (byte) 23);
                ?? imageView2 = new ImageView(context);
                ieVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                ieVar.addView((View) imageView2, euh.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new uh3(ieVar, (byte) 15));
                q9fVar = ieVar;
                break;
            case 6:
            default:
                q9fVar = new fje(context);
                break;
            case 7:
                i5 = ((e) ik4Var).currentAccount;
                q9fVar = new ek4(this, this.d, ik4Var, i5, ik4Var.r.a);
                break;
            case 8:
                q9fVar = new sj4(context);
                break;
            case 9:
                q9fVar = new yj4(ik4Var, context);
                break;
            case 10:
                Activity parentActivity = ik4Var.getParentActivity();
                i6 = ((e) ik4Var).currentAccount;
                uleVar2 = ((e) ik4Var).resourceProvider;
                q9fVar = new ie8(2, i6, uleVar2, parentActivity);
                break;
            case 11:
                uleVar3 = ((e) ik4Var).resourceProvider;
                q9fVar = new zj4(context, uleVar3);
                break;
        }
        return new ci9(q9fVar);
    }

    @Override
    public final void y(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 2 && i == 9) {
            ik4 ik4Var = this.e;
            ((yj4) ci9Var.a).e(nn.cloneSpans(ik4Var.x, -1, ik4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(ci9 ci9Var) {
        if (ci9Var.f == 2) {
            ex3 ex3Var = (ex3) ci9Var.a;
            ex3Var.b.m(true);
            ex3Var.b.l();
        }
    }
}
