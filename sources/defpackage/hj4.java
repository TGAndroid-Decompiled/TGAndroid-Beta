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
public final class hj4 extends oa {
    public final Context d;
    public final kj4 e;

    public hj4(kj4 kj4Var, Context context) {
        this.e = kj4Var;
        this.d = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
        bj4 bj4Var = (bj4) this.e.Q.get(i);
        if (bj4Var == null) {
            return 3;
        }
        return bj4Var.a;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        kj4 kj4Var = this.e;
        ArrayList arrayList = kj4Var.Q;
        bj4 bj4Var = (bj4) arrayList.get(i);
        if (bj4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((bj4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = bh9Var.f;
            View view = bh9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((fvb) view).setText(bj4Var.d);
                                return;
                            case 7:
                                ((ej4) view).e(bj4Var.m, z);
                                return;
                            case 8:
                                ti4 ti4Var = (ti4) view;
                                if (ti4Var.c != z) {
                                    ti4Var.c = z;
                                    ti4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                zi4 zi4Var = (zi4) view;
                                kj4Var.J = zi4Var;
                                zi4Var.e(bn.cloneSpans(kj4Var.x, -1, zi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                zi4 zi4Var2 = kj4Var.J;
                                if (kj4Var.getUserConfig().p()) {
                                    i7 = kj4Var.F;
                                }
                                zi4Var2.d(i7, false);
                                kj4Var.J.setText(fi6.M0(2131750576, null));
                                return;
                            case 10:
                                qc8 qc8Var = (qc8) view;
                                qc8Var.setCloseAsLock(!kj4Var.getUserConfig().p());
                                if (kj4Var.getUserConfig().p()) {
                                    i7 = kj4Var.F;
                                }
                                qc8Var.a(i7, false);
                                qc8Var.setOnColorClick(new tx1(this, qc8Var, (byte) 22));
                                return;
                            case 11:
                                aj4 aj4Var = (aj4) view;
                                kj4Var.K = aj4Var;
                                aj4Var.setText(bj4Var.d);
                                mj mjVar = aj4Var.r;
                                mjVar.setText(bj4Var.e);
                                mjVar.setOnClickListener(bj4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    ri4 ri4Var = (ri4) view;
                    boolean z3 = bj4Var.l;
                    ImageView imageView = ri4Var.a;
                    TextView textView = ri4Var.b;
                    if (z3) {
                        i2 = vxb.k7;
                    } else {
                        i2 = vxb.i6;
                    }
                    xyb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = vxb.j7;
                    } else {
                        i3 = vxb.k6;
                    }
                    xyb.X(textView, i3, null);
                    int i8 = bj4Var.k;
                    String str = bj4Var.d;
                    ImageView imageView2 = ri4Var.a;
                    if (!fi6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (fi6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = bm.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = bm.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = ri4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        ri4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (ri4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = bm.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(f73.h).start();
                        } else {
                            if (z2) {
                                f2 = bm.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    ri4Var.d = z;
                    ri4Var.setWillNotDraw(!z);
                    ri4Var.c = i8;
                    return;
                }
                tkc tkcVar = (tkc) view;
                String str2 = bj4Var.i;
                if (str2 != null) {
                    tkcVar.d(str2, bj4Var.d, null, z);
                    return;
                }
                long j = bj4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = kj4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = fi6.M0(2131753143, null);
                        } else if (X1.contact) {
                            M02 = fi6.M0(2131750751, null);
                        } else {
                            M02 = fi6.M0(2131750678, null);
                        }
                        tkcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = kj4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (bf2.Y(M03)) {
                        M0 = fi6.M0(2131751949, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = bf2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = fi6.H(',', "Subscribers", i9);
                        } else {
                            M0 = fi6.H(',', "Members", i9);
                        }
                    } else if (!bf2.t0(M03)) {
                        if (bf2.T(M03) && !M03.megagroup) {
                            M0 = fi6.M0(2131752293, null);
                        } else {
                            M0 = fi6.M0(2131748359, null);
                        }
                    } else if (bf2.T(M03) && !M03.megagroup) {
                        M0 = fi6.M0(2131752282, null);
                    } else {
                        M0 = fi6.M0(2131748356, null);
                    }
                    tkcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            tl5 tl5Var = (tl5) view;
            boolean z4 = bj4Var.f;
            String str3 = bj4Var.d;
            if (z4) {
                tl5Var.setText(kj4.F0(0, str3, false));
            } else {
                tl5Var.setText(str3);
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        rxb rxbVar;
        int i2;
        tkc tkcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        rxb rxbVar2;
        rxb rxbVar3;
        Context context = this.d;
        kj4 kj4Var = this.e;
        switch (i) {
            case 0:
                view = new tl5(context, 22);
                tkcVar = view;
                break;
            case 1:
                tkc tkcVar2 = new tkc(context, 6, 0, false);
                tkcVar2.setSelfAsSavedMessages(true);
                tkcVar = tkcVar2;
                break;
            case 2:
                String M0 = fi6.M0(2131750691, null);
                rxbVar = ((e) kj4Var).resourceProvider;
                ?? mw3Var = new mw3(this.d, (jwa) kj4Var.fragmentView, M0, false, 12, rxbVar);
                kj4Var.L = mw3Var;
                mw3Var.r = false;
                mw3Var.s = true;
                jw3 jw3Var = mw3Var.b;
                jw3Var.getEditText().setEmojiColor(Integer.valueOf(kj4Var.getThemedColor(vxb.xi)));
                jw3Var.setEmojiViewCacheType(25);
                jw3Var.setText(kj4Var.x);
                i2 = ((e) kj4Var).currentAccount;
                qm.r(i2, kj4Var.y);
                vw3 editText = jw3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                jw3Var.getEditText().setImeOptions(268435462);
                tkcVar = mw3Var;
                break;
            case 3:
                tkcVar = new wla(context, (ms9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (fi6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, x2f.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (fi6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (fi6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = fi6.a0;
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
                frameLayout.addView(textView, x2f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                tkcVar = frameLayout;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                kdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                kdVar.addView((View) imageView2, x2f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vh3(kdVar, (byte) 14));
                view = kdVar;
                tkcVar = view;
                break;
            case 6:
            default:
                tkcVar = new fvb(context);
                break;
            case 7:
                i5 = ((e) kj4Var).currentAccount;
                tkcVar = new gj4(this, this.d, kj4Var, i5, kj4Var.r.a);
                break;
            case 8:
                tkcVar = new ti4(context);
                break;
            case 9:
                tkcVar = new zi4(kj4Var, context);
                break;
            case 10:
                Activity parentActivity = kj4Var.getParentActivity();
                i6 = ((e) kj4Var).currentAccount;
                rxbVar2 = ((e) kj4Var).resourceProvider;
                tkcVar = new qc8(2, i6, rxbVar2, parentActivity);
                break;
            case 11:
                rxbVar3 = ((e) kj4Var).resourceProvider;
                tkcVar = new aj4(context, rxbVar3);
                break;
        }
        return new bh9(tkcVar);
    }

    @Override
    public final void y(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 2 && i == 9) {
            kj4 kj4Var = this.e;
            ((zi4) bh9Var.a).e(bn.cloneSpans(kj4Var.x, -1, kj4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(bh9 bh9Var) {
        if (bh9Var.f == 2) {
            mw3 mw3Var = (mw3) bh9Var.a;
            mw3Var.b.m(true);
            mw3Var.b.l();
        }
    }
}
