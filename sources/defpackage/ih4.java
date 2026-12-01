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
public final class ih4 extends ka {
    public final Context d;
    public final lh4 e;

    public ih4(lh4 lh4Var, Context context) {
        this.e = lh4Var;
        this.d = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
        bh4 bh4Var = (bh4) this.e.Q.get(i);
        if (bh4Var == null) {
            return 3;
        }
        return bh4Var.a;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        lh4 lh4Var = this.e;
        ArrayList arrayList = lh4Var.Q;
        bh4 bh4Var = (bh4) arrayList.get(i);
        if (bh4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((bh4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = vc9Var.f;
            View view = vc9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((iqb) view).setText(bh4Var.d);
                                return;
                            case 7:
                                ((fh4) view).e(bh4Var.m, z);
                                return;
                            case 8:
                                sg4 sg4Var = (sg4) view;
                                if (sg4Var.c != z) {
                                    sg4Var.c = z;
                                    sg4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                zg4 zg4Var = (zg4) view;
                                lh4Var.J = zg4Var;
                                zg4Var.e(gm.cloneSpans(lh4Var.x, -1, zg4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                zg4 zg4Var2 = lh4Var.J;
                                if (lh4Var.getUserConfig().p()) {
                                    i7 = lh4Var.F;
                                }
                                zg4Var2.d(i7, false);
                                lh4Var.J.setText(ue6.M0(2131750574, null));
                                return;
                            case 10:
                                j88 j88Var = (j88) view;
                                j88Var.setCloseAsLock(!lh4Var.getUserConfig().p());
                                if (lh4Var.getUserConfig().p()) {
                                    i7 = lh4Var.F;
                                }
                                j88Var.a(i7, false);
                                j88Var.setOnColorClick(new gy1(this, j88Var, (byte) 21));
                                return;
                            case 11:
                                ah4 ah4Var = (ah4) view;
                                lh4Var.K = ah4Var;
                                ah4Var.setText(bh4Var.d);
                                ri riVar = ah4Var.r;
                                riVar.setText(bh4Var.e);
                                riVar.setOnClickListener(bh4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    qg4 qg4Var = (qg4) view;
                    boolean z3 = bh4Var.l;
                    ImageView imageView = qg4Var.a;
                    TextView textView = qg4Var.b;
                    if (z3) {
                        i2 = zsb.q7;
                    } else {
                        i2 = zsb.o6;
                    }
                    xtb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = zsb.p7;
                    } else {
                        i3 = zsb.q6;
                    }
                    xtb.X(textView, i3, null);
                    int i8 = bh4Var.k;
                    String str = bh4Var.d;
                    ImageView imageView2 = qg4Var.a;
                    if (!ue6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (ue6.a0) {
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
                    Boolean bool = qg4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        qg4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (qg4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = gl.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(q53.h).start();
                        } else {
                            if (z2) {
                                f2 = gl.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    qg4Var.d = z;
                    qg4Var.setWillNotDraw(!z);
                    qg4Var.c = i8;
                    return;
                }
                vfc vfcVar = (vfc) view;
                String str2 = bh4Var.i;
                if (str2 != null) {
                    vfcVar.d(str2, bh4Var.d, null, z);
                    return;
                }
                long j = bh4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = lh4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = ue6.M0(2131753141, null);
                        } else if (X1.contact) {
                            M02 = ue6.M0(2131750749, null);
                        } else {
                            M02 = ue6.M0(2131750676, null);
                        }
                        vfcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = lh4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (ae2.Y(M03)) {
                        M0 = ue6.M0(2131751947, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = ae2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = ue6.H(',', "Subscribers", i9);
                        } else {
                            M0 = ue6.H(',', "Members", i9);
                        }
                    } else if (!ae2.t0(M03)) {
                        if (ae2.T(M03) && !M03.megagroup) {
                            M0 = ue6.M0(2131752291, null);
                        } else {
                            M0 = ue6.M0(2131748387, null);
                        }
                    } else if (ae2.T(M03) && !M03.megagroup) {
                        M0 = ue6.M0(2131752280, null);
                    } else {
                        M0 = ue6.M0(2131748384, null);
                    }
                    vfcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            li5 li5Var = (li5) view;
            boolean z4 = bh4Var.f;
            String str3 = bh4Var.d;
            if (z4) {
                li5Var.setText(lh4.D0(0, str3, false));
            } else {
                li5Var.setText(str3);
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        vsb vsbVar;
        int i2;
        vfc vfcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        vsb vsbVar2;
        vsb vsbVar3;
        Context context = this.d;
        lh4 lh4Var = this.e;
        switch (i) {
            case 0:
                view = new li5(context, 22);
                vfcVar = view;
                break;
            case 1:
                vfc vfcVar2 = new vfc(context, 6, 0, false);
                vfcVar2.setSelfAsSavedMessages(true);
                vfcVar = vfcVar2;
                break;
            case 2:
                String M0 = ue6.M0(2131750689, null);
                vsbVar = ((e) lh4Var).resourceProvider;
                ?? wu3Var = new wu3(this.d, (sra) lh4Var.fragmentView, M0, false, 12, vsbVar);
                lh4Var.L = wu3Var;
                wu3Var.r = false;
                wu3Var.s = true;
                tu3 tu3Var = wu3Var.b;
                tu3Var.getEditText().setEmojiColor(Integer.valueOf(lh4Var.getThemedColor(zsb.Fi)));
                tu3Var.setEmojiViewCacheType(25);
                tu3Var.setText(lh4Var.x);
                i2 = ((e) lh4Var).currentAccount;
                vl.r(i2, lh4Var.y);
                fv3 editText = tu3Var.getEditText();
                editText.addTextChangedListener(new fi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(gl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                tu3Var.getEditText().setImeOptions(268435462);
                vfcVar = wu3Var;
                break;
            case 3:
                vfcVar = new lha(context, (jm9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (ue6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, rxe.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (ue6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (ue6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = ue6.a0;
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
                frameLayout.addView(textView, rxe.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                vfcVar = frameLayout;
                break;
            case 5:
                yc ycVar = new yc(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                ycVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                ycVar.addView((View) imageView2, rxe.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new ri3(ycVar, (byte) 13));
                view = ycVar;
                vfcVar = view;
                break;
            case 6:
            default:
                vfcVar = new iqb(context);
                break;
            case 7:
                i5 = ((e) lh4Var).currentAccount;
                vfcVar = new hh4(this, this.d, lh4Var, i5, lh4Var.r.a);
                break;
            case 8:
                vfcVar = new sg4(context);
                break;
            case 9:
                vfcVar = new zg4(lh4Var, context);
                break;
            case 10:
                Activity parentActivity = lh4Var.getParentActivity();
                i6 = ((e) lh4Var).currentAccount;
                vsbVar2 = ((e) lh4Var).resourceProvider;
                vfcVar = new j88(2, i6, vsbVar2, parentActivity);
                break;
            case 11:
                vsbVar3 = ((e) lh4Var).resourceProvider;
                vfcVar = new ah4(context, vsbVar3);
                break;
        }
        return new vc9(vfcVar);
    }

    @Override
    public final void y(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i != 2 && i == 9) {
            lh4 lh4Var = this.e;
            ((zg4) vc9Var.a).e(gm.cloneSpans(lh4Var.x, -1, lh4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(vc9 vc9Var) {
        if (vc9Var.f == 2) {
            wu3 wu3Var = (wu3) vc9Var.a;
            wu3Var.b.m(true);
            wu3Var.b.l();
        }
    }
}
