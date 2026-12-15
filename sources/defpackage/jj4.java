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
public final class jj4 extends oa {
    public final Context d;
    public final mj4 e;

    public jj4(mj4 mj4Var, Context context) {
        this.e = mj4Var;
        this.d = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        dj4 dj4Var = (dj4) this.e.Q.get(i);
        if (dj4Var == null) {
            return 3;
        }
        return dj4Var.a;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        mj4 mj4Var = this.e;
        ArrayList arrayList = mj4Var.Q;
        dj4 dj4Var = (dj4) arrayList.get(i);
        if (dj4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((dj4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = eh9Var.f;
            View view = eh9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((mvb) view).setText(dj4Var.d);
                                return;
                            case 7:
                                ((gj4) view).e(dj4Var.m, z);
                                return;
                            case 8:
                                vi4 vi4Var = (vi4) view;
                                if (vi4Var.c != z) {
                                    vi4Var.c = z;
                                    vi4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                bj4 bj4Var = (bj4) view;
                                mj4Var.J = bj4Var;
                                bj4Var.e(bn.cloneSpans(mj4Var.x, -1, bj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                bj4 bj4Var2 = mj4Var.J;
                                if (mj4Var.getUserConfig().p()) {
                                    i7 = mj4Var.F;
                                }
                                bj4Var2.d(i7, false);
                                mj4Var.J.setText(hi6.M0(2131750576, null));
                                return;
                            case 10:
                                tc8 tc8Var = (tc8) view;
                                tc8Var.setCloseAsLock(!mj4Var.getUserConfig().p());
                                if (mj4Var.getUserConfig().p()) {
                                    i7 = mj4Var.F;
                                }
                                tc8Var.a(i7, false);
                                tc8Var.setOnColorClick(new ux1(this, tc8Var, (byte) 22));
                                return;
                            case 11:
                                cj4 cj4Var = (cj4) view;
                                mj4Var.K = cj4Var;
                                cj4Var.setText(dj4Var.d);
                                mj mjVar = cj4Var.r;
                                mjVar.setText(dj4Var.e);
                                mjVar.setOnClickListener(dj4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    ti4 ti4Var = (ti4) view;
                    boolean z3 = dj4Var.l;
                    ImageView imageView = ti4Var.a;
                    TextView textView = ti4Var.b;
                    if (z3) {
                        i2 = cyb.k7;
                    } else {
                        i2 = cyb.i6;
                    }
                    ezb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = cyb.j7;
                    } else {
                        i3 = cyb.k6;
                    }
                    ezb.X(textView, i3, null);
                    int i8 = dj4Var.k;
                    String str = dj4Var.d;
                    ImageView imageView2 = ti4Var.a;
                    if (!hi6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (hi6.a0) {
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
                    Boolean bool = ti4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        ti4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (ti4Var.c == i8) {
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
                    ti4Var.d = z;
                    ti4Var.setWillNotDraw(!z);
                    ti4Var.c = i8;
                    return;
                }
                alc alcVar = (alc) view;
                String str2 = dj4Var.i;
                if (str2 != null) {
                    alcVar.d(str2, dj4Var.d, null, z);
                    return;
                }
                long j = dj4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = mj4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = hi6.M0(2131753143, null);
                        } else if (X1.contact) {
                            M02 = hi6.M0(2131750751, null);
                        } else {
                            M02 = hi6.M0(2131750678, null);
                        }
                        alcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = mj4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (bf2.Y(M03)) {
                        M0 = hi6.M0(2131751949, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = bf2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = hi6.H(',', "Subscribers", i9);
                        } else {
                            M0 = hi6.H(',', "Members", i9);
                        }
                    } else if (!bf2.t0(M03)) {
                        if (bf2.T(M03) && !M03.megagroup) {
                            M0 = hi6.M0(2131752293, null);
                        } else {
                            M0 = hi6.M0(2131748359, null);
                        }
                    } else if (bf2.T(M03) && !M03.megagroup) {
                        M0 = hi6.M0(2131752282, null);
                    } else {
                        M0 = hi6.M0(2131748356, null);
                    }
                    alcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            vl5 vl5Var = (vl5) view;
            boolean z4 = dj4Var.f;
            String str3 = dj4Var.d;
            if (z4) {
                vl5Var.setText(mj4.F0(0, str3, false));
            } else {
                vl5Var.setText(str3);
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        yxb yxbVar;
        int i2;
        alc alcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        yxb yxbVar2;
        yxb yxbVar3;
        Context context = this.d;
        mj4 mj4Var = this.e;
        switch (i) {
            case 0:
                view = new vl5(context, 22);
                alcVar = view;
                break;
            case 1:
                alc alcVar2 = new alc(context, 6, 0, false);
                alcVar2.setSelfAsSavedMessages(true);
                alcVar = alcVar2;
                break;
            case 2:
                String M0 = hi6.M0(2131750691, null);
                yxbVar = ((e) mj4Var).resourceProvider;
                ?? ow3Var = new ow3(this.d, (mwa) mj4Var.fragmentView, M0, false, 12, yxbVar);
                mj4Var.L = ow3Var;
                ow3Var.r = false;
                ow3Var.s = true;
                lw3 lw3Var = ow3Var.b;
                lw3Var.getEditText().setEmojiColor(Integer.valueOf(mj4Var.getThemedColor(cyb.xi)));
                lw3Var.setEmojiViewCacheType(25);
                lw3Var.setText(mj4Var.x);
                i2 = ((e) mj4Var).currentAccount;
                qm.r(i2, mj4Var.y);
                xw3 editText = lw3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                lw3Var.getEditText().setImeOptions(268435462);
                alcVar = ow3Var;
                break;
            case 3:
                alcVar = new zla(context, (ps9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (hi6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, h3f.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (hi6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (hi6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = hi6.a0;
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
                frameLayout.addView(textView, h3f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                alcVar = frameLayout;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                kdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                kdVar.addView((View) imageView2, h3f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vh3(kdVar, (byte) 14));
                view = kdVar;
                alcVar = view;
                break;
            case 6:
            default:
                alcVar = new mvb(context);
                break;
            case 7:
                i5 = ((e) mj4Var).currentAccount;
                alcVar = new ij4(this, this.d, mj4Var, i5, mj4Var.r.a);
                break;
            case 8:
                alcVar = new vi4(context);
                break;
            case 9:
                alcVar = new bj4(mj4Var, context);
                break;
            case 10:
                Activity parentActivity = mj4Var.getParentActivity();
                i6 = ((e) mj4Var).currentAccount;
                yxbVar2 = ((e) mj4Var).resourceProvider;
                alcVar = new tc8(2, i6, yxbVar2, parentActivity);
                break;
            case 11:
                yxbVar3 = ((e) mj4Var).resourceProvider;
                alcVar = new cj4(context, yxbVar3);
                break;
        }
        return new eh9(alcVar);
    }

    @Override
    public final void y(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 2 && i == 9) {
            mj4 mj4Var = this.e;
            ((bj4) eh9Var.a).e(bn.cloneSpans(mj4Var.x, -1, mj4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(eh9 eh9Var) {
        if (eh9Var.f == 2) {
            ow3 ow3Var = (ow3) eh9Var.a;
            ow3Var.b.m(true);
            ow3Var.b.l();
        }
    }
}
