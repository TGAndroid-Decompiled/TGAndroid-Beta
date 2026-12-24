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
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        cj4 cj4Var = (cj4) this.e.Q.get(i);
        if (cj4Var == null) {
            return 3;
        }
        return cj4Var.a;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        kj4 kj4Var = this.e;
        ArrayList arrayList = kj4Var.Q;
        cj4 cj4Var = (cj4) arrayList.get(i);
        if (cj4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((cj4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = cj9Var.f;
            View view = cj9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((wxb) view).setText(cj4Var.d);
                                return;
                            case 7:
                                ((ej4) view).e(cj4Var.m, z);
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
                                aj4 aj4Var = (aj4) view;
                                kj4Var.J = aj4Var;
                                aj4Var.e(bn.cloneSpans(kj4Var.x, -1, aj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                aj4 aj4Var2 = kj4Var.J;
                                if (kj4Var.getUserConfig().p()) {
                                    i7 = kj4Var.F;
                                }
                                aj4Var2.d(i7, false);
                                kj4Var.J.setText(wi6.M0(2131750573, null));
                                return;
                            case 10:
                                ke8 ke8Var = (ke8) view;
                                ke8Var.setCloseAsLock(!kj4Var.getUserConfig().p());
                                if (kj4Var.getUserConfig().p()) {
                                    i7 = kj4Var.F;
                                }
                                ke8Var.a(i7, false);
                                ke8Var.setOnColorClick(new nx1(this, ke8Var, (byte) 23));
                                return;
                            case 11:
                                bj4 bj4Var = (bj4) view;
                                kj4Var.K = bj4Var;
                                bj4Var.setText(cj4Var.d);
                                mj mjVar = bj4Var.r;
                                mjVar.setText(cj4Var.e);
                                mjVar.setOnClickListener(cj4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    ri4 ri4Var = (ri4) view;
                    boolean z3 = cj4Var.l;
                    ImageView imageView = ri4Var.a;
                    TextView textView = ri4Var.b;
                    if (z3) {
                        i2 = p0c.k7;
                    } else {
                        i2 = p0c.i6;
                    }
                    r1c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = p0c.j7;
                    } else {
                        i3 = p0c.k6;
                    }
                    r1c.X(textView, i3, null);
                    int i8 = cj4Var.k;
                    String str = cj4Var.d;
                    ImageView imageView2 = ri4Var.a;
                    if (!wi6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (wi6.a0) {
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
                            animate.translationX(f2).setDuration(180L).setInterpolator(a73.h).start();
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
                wnc wncVar = (wnc) view;
                String str2 = cj4Var.i;
                if (str2 != null) {
                    wncVar.d(str2, cj4Var.d, null, z);
                    return;
                }
                long j = cj4Var.h;
                if (j > 0) {
                    TLRPC.User Z1 = kj4Var.getMessagesController().Z1(Long.valueOf(j));
                    if (Z1 != null) {
                        if (Z1.bot) {
                            M02 = wi6.M0(2131753143, null);
                        } else if (Z1.contact) {
                            M02 = wi6.M0(2131750748, null);
                        } else {
                            M02 = wi6.M0(2131750675, null);
                        }
                        wncVar.d(Z1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = kj4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (bf2.Y(M03)) {
                        M0 = wi6.M0(2131751946, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = bf2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = wi6.H(',', "Subscribers", i9);
                        } else {
                            M0 = wi6.H(',', "Members", i9);
                        }
                    } else if (!bf2.t0(M03)) {
                        if (bf2.T(M03) && !M03.megagroup) {
                            M0 = wi6.M0(2131752290, null);
                        } else {
                            M0 = wi6.M0(2131748310, null);
                        }
                    } else if (bf2.T(M03) && !M03.megagroup) {
                        M0 = wi6.M0(2131752279, null);
                    } else {
                        M0 = wi6.M0(2131748307, null);
                    }
                    wncVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            jm5 jm5Var = (jm5) view;
            boolean z4 = cj4Var.f;
            String str3 = cj4Var.d;
            if (z4) {
                jm5Var.setText(kj4.F0(0, str3, false));
            } else {
                jm5Var.setText(str3);
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        k0c k0cVar;
        int i2;
        wnc wncVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        k0c k0cVar2;
        k0c k0cVar3;
        Context context = this.d;
        kj4 kj4Var = this.e;
        switch (i) {
            case 0:
                view = new jm5(context, 22);
                wncVar = view;
                break;
            case 1:
                wnc wncVar2 = new wnc(context, 6, 0, false);
                wncVar2.setSelfAsSavedMessages(true);
                wncVar = wncVar2;
                break;
            case 2:
                String M0 = wi6.M0(2131750688, null);
                k0cVar = ((e) kj4Var).resourceProvider;
                ?? qw3Var = new qw3(this.d, (oya) kj4Var.fragmentView, M0, false, 12, k0cVar);
                kj4Var.L = qw3Var;
                qw3Var.r = false;
                qw3Var.s = true;
                nw3 nw3Var = qw3Var.b;
                nw3Var.getEditText().setEmojiColor(Integer.valueOf(kj4Var.getThemedColor(p0c.xi)));
                nw3Var.setEmojiViewCacheType(25);
                nw3Var.setText(kj4Var.x);
                i2 = ((e) kj4Var).currentAccount;
                qm.r(i2, kj4Var.y);
                zw3 editText = nw3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                nw3Var.getEditText().setImeOptions(268435462);
                wncVar = qw3Var;
                break;
            case 3:
                wncVar = new aoa(context, (nu9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (wi6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, o6f.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (wi6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (wi6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = wi6.a0;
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
                frameLayout.addView(textView, o6f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                wncVar = frameLayout;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                kdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                kdVar.addView((View) imageView2, o6f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new th3(kdVar, (byte) 14));
                view = kdVar;
                wncVar = view;
                break;
            case 6:
            default:
                wncVar = new wxb(context);
                break;
            case 7:
                i5 = ((e) kj4Var).currentAccount;
                wncVar = new gj4(this, this.d, kj4Var, i5, kj4Var.r.a);
                break;
            case 8:
                wncVar = new ti4(context);
                break;
            case 9:
                wncVar = new aj4(kj4Var, context);
                break;
            case 10:
                Activity parentActivity = kj4Var.getParentActivity();
                i6 = ((e) kj4Var).currentAccount;
                k0cVar2 = ((e) kj4Var).resourceProvider;
                wncVar = new ke8(2, i6, k0cVar2, parentActivity);
                break;
            case 11:
                k0cVar3 = ((e) kj4Var).resourceProvider;
                wncVar = new bj4(context, k0cVar3);
                break;
        }
        return new cj9(wncVar);
    }

    @Override
    public final void y(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 2 && i == 9) {
            kj4 kj4Var = this.e;
            ((aj4) cj9Var.a).e(bn.cloneSpans(kj4Var.x, -1, kj4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(cj9 cj9Var) {
        if (cj9Var.f == 2) {
            qw3 qw3Var = (qw3) cj9Var.a;
            qw3Var.b.m(true);
            qw3Var.b.l();
        }
    }
}
