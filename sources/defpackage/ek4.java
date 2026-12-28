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
public final class ek4 extends ma {
    public final Context d;
    public final hk4 e;

    public ek4(hk4 hk4Var, Context context) {
        this.e = hk4Var;
        this.d = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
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
        zj4 zj4Var = (zj4) this.e.T.get(i);
        if (zj4Var == null) {
            return 3;
        }
        return zj4Var.a;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        hk4 hk4Var = this.e;
        ArrayList arrayList = hk4Var.T;
        zj4 zj4Var = (zj4) arrayList.get(i);
        if (zj4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((zj4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = kg9Var.f;
            View view = kg9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((jge) view).setText(zj4Var.d);
                                return;
                            case 7:
                                ((bk4) view).e(zj4Var.m, z);
                                return;
                            case 8:
                                qj4 qj4Var = (qj4) view;
                                if (qj4Var.c != z) {
                                    qj4Var.c = z;
                                    qj4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                xj4 xj4Var = (xj4) view;
                                hk4Var.M = xj4Var;
                                xj4Var.e(nn.cloneSpans(hk4Var.x, -1, xj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                xj4 xj4Var2 = hk4Var.M;
                                if (hk4Var.getUserConfig().p()) {
                                    i7 = hk4Var.I;
                                }
                                xj4Var2.d(i7, false);
                                hk4Var.M.setText(ki6.M0(2131750540, null));
                                return;
                            case 10:
                                pc8 pc8Var = (pc8) view;
                                pc8Var.setCloseAsLock(!hk4Var.getUserConfig().p());
                                if (hk4Var.getUserConfig().p()) {
                                    i7 = hk4Var.I;
                                }
                                pc8Var.a(i7, false);
                                pc8Var.setOnColorClick(new av1(this, pc8Var, (byte) 24));
                                return;
                            case 11:
                                yj4 yj4Var = (yj4) view;
                                hk4Var.N = yj4Var;
                                yj4Var.setText(zj4Var.d);
                                ck ckVar = yj4Var.r;
                                ckVar.setText(zj4Var.e);
                                ckVar.setOnClickListener(zj4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    oj4 oj4Var = (oj4) view;
                    boolean z3 = zj4Var.l;
                    ImageView imageView = oj4Var.a;
                    TextView textView = oj4Var.b;
                    if (z3) {
                        i2 = aje.k7;
                    } else {
                        i2 = aje.i6;
                    }
                    cke.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = aje.j7;
                    } else {
                        i3 = aje.k6;
                    }
                    cke.X(textView, i3, null);
                    int i8 = zj4Var.k;
                    String str = zj4Var.d;
                    ImageView imageView2 = oj4Var.a;
                    if (!ki6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (ki6.a0) {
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
                    Boolean bool = oj4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        oj4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (oj4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = nm.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(h63.h).start();
                        } else {
                            if (z2) {
                                f2 = nm.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    oj4Var.d = z;
                    oj4Var.setWillNotDraw(!z);
                    oj4Var.c = i8;
                    return;
                }
                y5f y5fVar = (y5f) view;
                String str2 = zj4Var.i;
                if (str2 != null) {
                    y5fVar.e(str2, zj4Var.d, null, z);
                    return;
                }
                long j = zj4Var.h;
                if (j > 0) {
                    qzc b2 = hk4Var.getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        if (b2.bot) {
                            M02 = ki6.M0(2131753111, null);
                        } else if (b2.contact) {
                            M02 = ki6.M0(2131750715, null);
                        } else {
                            M02 = ki6.M0(2131750642, null);
                        }
                        y5fVar.e(b2, null, M02, z);
                        return;
                    }
                    return;
                }
                tub O0 = hk4Var.getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    if (pe2.Y(O0)) {
                        M0 = ki6.M0(2131751913, null);
                    } else if (O0.participants_count != 0) {
                        boolean V = pe2.V(O0);
                        int i9 = O0.participants_count;
                        if (V) {
                            M0 = ki6.H(',', "Subscribers", i9);
                        } else {
                            M0 = ki6.H(',', "Members", i9);
                        }
                    } else if (!pe2.t0(O0)) {
                        if (pe2.T(O0) && !O0.megagroup) {
                            M0 = ki6.M0(2131752258, null);
                        } else {
                            M0 = ki6.M0(2131748280, null);
                        }
                    } else if (pe2.T(O0) && !O0.megagroup) {
                        M0 = ki6.M0(2131752247, null);
                    } else {
                        M0 = ki6.M0(2131748277, null);
                    }
                    y5fVar.e(O0, null, M0, z);
                    return;
                }
                return;
            }
            zl5 zl5Var = (zl5) view;
            boolean z4 = zj4Var.f;
            String str3 = zj4Var.d;
            if (z4) {
                zl5Var.setText(hk4.M0(0, str3, false));
            } else {
                zl5Var.setText(str3);
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        wie wieVar;
        int i2;
        y5f y5fVar;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        wie wieVar2;
        wie wieVar3;
        Context context = this.d;
        hk4 hk4Var = this.e;
        switch (i) {
            case 0:
                y5fVar = new zl5(context, 22);
                break;
            case 1:
                y5f y5fVar2 = new y5f(context, 6, 0, false);
                y5fVar2.setSelfAsSavedMessages(true);
                y5fVar = y5fVar2;
                break;
            case 2:
                String M0 = ki6.M0(2131750655, null);
                wieVar = ((e) hk4Var).resourceProvider;
                ?? dx3Var = new dx3(this.d, (zua) hk4Var.fragmentView, M0, false, 12, wieVar);
                hk4Var.O = dx3Var;
                dx3Var.r = false;
                dx3Var.s = true;
                ax3 ax3Var = dx3Var.b;
                ax3Var.getEditText().setEmojiColor(Integer.valueOf(hk4Var.getThemedColor(aje.xi)));
                ax3Var.setEmojiViewCacheType(25);
                ax3Var.setText(hk4Var.x);
                i2 = ((e) hk4Var).currentAccount;
                cn.r(i2, hk4Var.y);
                nx3 editText = ax3Var.getEditText();
                editText.addTextChangedListener(new rj());
                editText.addTextChangedListener(new u(this, (byte) 27));
                editText.setPadding(nm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                ax3Var.getEditText().setImeOptions(268435462);
                y5fVar = dx3Var;
                break;
            case 3:
                y5fVar = new yka(context, (g59) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (ki6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, nqh.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (ki6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (ki6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = ki6.a0;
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
                frameLayout.addView(textView, nqh.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                y5fVar = frameLayout;
                break;
            case 5:
                ie ieVar = new ie(context, (byte) 23);
                ?? imageView2 = new ImageView(context);
                ieVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                ieVar.addView((View) imageView2, nqh.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new th3(ieVar, (byte) 15));
                y5fVar = ieVar;
                break;
            case 6:
            default:
                y5fVar = new jge(context);
                break;
            case 7:
                i5 = ((e) hk4Var).currentAccount;
                y5fVar = new dk4(this, this.d, hk4Var, i5, hk4Var.r.a);
                break;
            case 8:
                y5fVar = new qj4(context);
                break;
            case 9:
                y5fVar = new xj4(hk4Var, context);
                break;
            case 10:
                Activity parentActivity = hk4Var.getParentActivity();
                i6 = ((e) hk4Var).currentAccount;
                wieVar2 = ((e) hk4Var).resourceProvider;
                y5fVar = new pc8(2, i6, wieVar2, parentActivity);
                break;
            case 11:
                wieVar3 = ((e) hk4Var).resourceProvider;
                y5fVar = new yj4(context, wieVar3);
                break;
        }
        return new kg9(y5fVar);
    }

    @Override
    public final void y(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 2 && i == 9) {
            hk4 hk4Var = this.e;
            ((xj4) kg9Var.a).e(nn.cloneSpans(hk4Var.x, -1, hk4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(kg9 kg9Var) {
        if (kg9Var.f == 2) {
            dx3 dx3Var = (dx3) kg9Var.a;
            dx3Var.b.m(true);
            dx3Var.b.l();
        }
    }
}
