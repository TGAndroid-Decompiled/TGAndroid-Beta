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
public final class oi4 extends la {
    public final Context d;
    public final ri4 e;

    public oi4(ri4 ri4Var, Context context) {
        this.e = ri4Var;
        this.d = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        ii4 ii4Var = (ii4) this.e.Q.get(i);
        if (ii4Var == null) {
            return 3;
        }
        return ii4Var.a;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        ri4 ri4Var = this.e;
        ArrayList arrayList = ri4Var.Q;
        ii4 ii4Var = (ii4) arrayList.get(i);
        if (ii4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((ii4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = ue9Var.f;
            View view = ue9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((tsb) view).setText(ii4Var.d);
                                return;
                            case 7:
                                ((li4) view).e(ii4Var.m, z);
                                return;
                            case 8:
                                zh4 zh4Var = (zh4) view;
                                if (zh4Var.c != z) {
                                    zh4Var.c = z;
                                    zh4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                gi4 gi4Var = (gi4) view;
                                ri4Var.J = gi4Var;
                                gi4Var.e(pm.cloneSpans(ri4Var.x, -1, gi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                gi4 gi4Var2 = ri4Var.J;
                                if (ri4Var.getUserConfig().p()) {
                                    i7 = ri4Var.F;
                                }
                                gi4Var2.d(i7, false);
                                ri4Var.J.setText(ag6.M0(2131750574, null));
                                return;
                            case 10:
                                la8 la8Var = (la8) view;
                                la8Var.setCloseAsLock(!ri4Var.getUserConfig().p());
                                if (ri4Var.getUserConfig().p()) {
                                    i7 = ri4Var.F;
                                }
                                la8Var.a(i7, false);
                                la8Var.setOnColorClick(new ty1(this, la8Var, (byte) 21));
                                return;
                            case 11:
                                hi4 hi4Var = (hi4) view;
                                ri4Var.K = hi4Var;
                                hi4Var.setText(ii4Var.d);
                                aj ajVar = hi4Var.r;
                                ajVar.setText(ii4Var.e);
                                ajVar.setOnClickListener(ii4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    xh4 xh4Var = (xh4) view;
                    boolean z3 = ii4Var.l;
                    ImageView imageView = xh4Var.a;
                    TextView textView = xh4Var.b;
                    if (z3) {
                        i2 = lvb.q7;
                    } else {
                        i2 = lvb.o6;
                    }
                    jwb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = lvb.p7;
                    } else {
                        i3 = lvb.q6;
                    }
                    jwb.X(textView, i3, null);
                    int i8 = ii4Var.k;
                    String str = ii4Var.d;
                    ImageView imageView2 = xh4Var.a;
                    if (!ag6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (ag6.a0) {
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
                    Boolean bool = xh4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        xh4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (xh4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = pl.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(j63.h).start();
                        } else {
                            if (z2) {
                                f2 = pl.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    xh4Var.d = z;
                    xh4Var.setWillNotDraw(!z);
                    xh4Var.c = i8;
                    return;
                }
                kic kicVar = (kic) view;
                String str2 = ii4Var.i;
                if (str2 != null) {
                    kicVar.d(str2, ii4Var.d, null, z);
                    return;
                }
                long j = ii4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = ri4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = ag6.M0(2131753141, null);
                        } else if (X1.contact) {
                            M02 = ag6.M0(2131750749, null);
                        } else {
                            M02 = ag6.M0(2131750676, null);
                        }
                        kicVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = ri4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (ne2.Y(M03)) {
                        M0 = ag6.M0(2131751947, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = ne2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = ag6.H(',', "Subscribers", i9);
                        } else {
                            M0 = ag6.H(',', "Members", i9);
                        }
                    } else if (!ne2.t0(M03)) {
                        if (ne2.T(M03) && !M03.megagroup) {
                            M0 = ag6.M0(2131752291, null);
                        } else {
                            M0 = ag6.M0(2131748384, null);
                        }
                    } else if (ne2.T(M03) && !M03.megagroup) {
                        M0 = ag6.M0(2131752280, null);
                    } else {
                        M0 = ag6.M0(2131748381, null);
                    }
                    kicVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            pj5 pj5Var = (pj5) view;
            boolean z4 = ii4Var.f;
            String str3 = ii4Var.d;
            if (z4) {
                pj5Var.setText(ri4.E0(0, str3, false));
            } else {
                pj5Var.setText(str3);
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        hvb hvbVar;
        int i2;
        kic kicVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        hvb hvbVar2;
        hvb hvbVar3;
        Context context = this.d;
        ri4 ri4Var = this.e;
        switch (i) {
            case 0:
                view = new pj5(context, 22);
                kicVar = view;
                break;
            case 1:
                kic kicVar2 = new kic(context, 6, 0, false);
                kicVar2.setSelfAsSavedMessages(true);
                kicVar = kicVar2;
                break;
            case 2:
                String M0 = ag6.M0(2131750689, null);
                hvbVar = ((e) ri4Var).resourceProvider;
                ?? sv3Var = new sv3(this.d, (bua) ri4Var.fragmentView, M0, false, 12, hvbVar);
                ri4Var.L = sv3Var;
                sv3Var.r = false;
                sv3Var.s = true;
                pv3 pv3Var = sv3Var.b;
                pv3Var.getEditText().setEmojiColor(Integer.valueOf(ri4Var.getThemedColor(lvb.Fi)));
                pv3Var.setEmojiViewCacheType(25);
                pv3Var.setText(ri4Var.x);
                i2 = ((e) ri4Var).currentAccount;
                em.r(i2, ri4Var.y);
                bw3 editText = pv3Var.getEditText();
                editText.addTextChangedListener(new oi());
                editText.addTextChangedListener(new c7(this, (byte) 23));
                editText.setPadding(pl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                pv3Var.getEditText().setImeOptions(268435462);
                kicVar = sv3Var;
                break;
            case 3:
                kicVar = new mja(context, (io9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (ag6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, j0f.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (ag6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (ag6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = ag6.a0;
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
                frameLayout.addView(textView, j0f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                kicVar = frameLayout;
                break;
            case 5:
                hd hdVar = new hd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                hdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                hdVar.addView((View) imageView2, j0f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new kj3(hdVar, (byte) 13));
                view = hdVar;
                kicVar = view;
                break;
            case 6:
            default:
                kicVar = new tsb(context);
                break;
            case 7:
                i5 = ((e) ri4Var).currentAccount;
                kicVar = new ni4(this, this.d, ri4Var, i5, ri4Var.r.a);
                break;
            case 8:
                kicVar = new zh4(context);
                break;
            case 9:
                kicVar = new gi4(ri4Var, context);
                break;
            case 10:
                Activity parentActivity = ri4Var.getParentActivity();
                i6 = ((e) ri4Var).currentAccount;
                hvbVar2 = ((e) ri4Var).resourceProvider;
                kicVar = new la8(2, i6, hvbVar2, parentActivity);
                break;
            case 11:
                hvbVar3 = ((e) ri4Var).resourceProvider;
                kicVar = new hi4(context, hvbVar3);
                break;
        }
        return new ue9(kicVar);
    }

    @Override
    public final void y(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 2 && i == 9) {
            ri4 ri4Var = this.e;
            ((gi4) ue9Var.a).e(pm.cloneSpans(ri4Var.x, -1, ri4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(ue9 ue9Var) {
        if (ue9Var.f == 2) {
            sv3 sv3Var = (sv3) ue9Var.a;
            sv3Var.b.m(true);
            sv3Var.b.l();
        }
    }
}
