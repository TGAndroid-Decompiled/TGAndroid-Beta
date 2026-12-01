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
public final class jh4 extends ka {
    public final Context d;
    public final mh4 e;

    public jh4(mh4 mh4Var, Context context) {
        this.e = mh4Var;
        this.d = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
        ch4 ch4Var = (ch4) this.e.Q.get(i);
        if (ch4Var == null) {
            return 3;
        }
        return ch4Var.a;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        mh4 mh4Var = this.e;
        ArrayList arrayList = mh4Var.Q;
        ch4 ch4Var = (ch4) arrayList.get(i);
        if (ch4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((ch4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = yc9Var.f;
            View view = yc9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((lqb) view).setText(ch4Var.d);
                                return;
                            case 7:
                                ((gh4) view).e(ch4Var.m, z);
                                return;
                            case 8:
                                tg4 tg4Var = (tg4) view;
                                if (tg4Var.c != z) {
                                    tg4Var.c = z;
                                    tg4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                ah4 ah4Var = (ah4) view;
                                mh4Var.J = ah4Var;
                                ah4Var.e(gm.cloneSpans(mh4Var.x, -1, ah4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                ah4 ah4Var2 = mh4Var.J;
                                if (mh4Var.getUserConfig().p()) {
                                    i7 = mh4Var.F;
                                }
                                ah4Var2.d(i7, false);
                                mh4Var.J.setText(ve6.M0(2131750574, null));
                                return;
                            case 10:
                                m88 m88Var = (m88) view;
                                m88Var.setCloseAsLock(!mh4Var.getUserConfig().p());
                                if (mh4Var.getUserConfig().p()) {
                                    i7 = mh4Var.F;
                                }
                                m88Var.a(i7, false);
                                m88Var.setOnColorClick(new gy1(this, m88Var, (byte) 21));
                                return;
                            case 11:
                                bh4 bh4Var = (bh4) view;
                                mh4Var.K = bh4Var;
                                bh4Var.setText(ch4Var.d);
                                ri riVar = bh4Var.r;
                                riVar.setText(ch4Var.e);
                                riVar.setOnClickListener(ch4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    rg4 rg4Var = (rg4) view;
                    boolean z3 = ch4Var.l;
                    ImageView imageView = rg4Var.a;
                    TextView textView = rg4Var.b;
                    if (z3) {
                        i2 = ctb.q7;
                    } else {
                        i2 = ctb.o6;
                    }
                    aub.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = ctb.p7;
                    } else {
                        i3 = ctb.q6;
                    }
                    aub.X(textView, i3, null);
                    int i8 = ch4Var.k;
                    String str = ch4Var.d;
                    ImageView imageView2 = rg4Var.a;
                    if (!ve6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (ve6.a0) {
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
                    Boolean bool = rg4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        rg4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (rg4Var.c == i8) {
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
                    rg4Var.d = z;
                    rg4Var.setWillNotDraw(!z);
                    rg4Var.c = i8;
                    return;
                }
                yfc yfcVar = (yfc) view;
                String str2 = ch4Var.i;
                if (str2 != null) {
                    yfcVar.d(str2, ch4Var.d, null, z);
                    return;
                }
                long j = ch4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = mh4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = ve6.M0(2131753141, null);
                        } else if (X1.contact) {
                            M02 = ve6.M0(2131750749, null);
                        } else {
                            M02 = ve6.M0(2131750676, null);
                        }
                        yfcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = mh4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (ae2.Y(M03)) {
                        M0 = ve6.M0(2131751947, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = ae2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = ve6.H(',', "Subscribers", i9);
                        } else {
                            M0 = ve6.H(',', "Members", i9);
                        }
                    } else if (!ae2.t0(M03)) {
                        if (ae2.T(M03) && !M03.megagroup) {
                            M0 = ve6.M0(2131752291, null);
                        } else {
                            M0 = ve6.M0(2131748387, null);
                        }
                    } else if (ae2.T(M03) && !M03.megagroup) {
                        M0 = ve6.M0(2131752280, null);
                    } else {
                        M0 = ve6.M0(2131748384, null);
                    }
                    yfcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            mi5 mi5Var = (mi5) view;
            boolean z4 = ch4Var.f;
            String str3 = ch4Var.d;
            if (z4) {
                mi5Var.setText(mh4.D0(0, str3, false));
            } else {
                mi5Var.setText(str3);
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        ysb ysbVar;
        int i2;
        yfc yfcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        ysb ysbVar2;
        ysb ysbVar3;
        Context context = this.d;
        mh4 mh4Var = this.e;
        switch (i) {
            case 0:
                view = new mi5(context, 22);
                yfcVar = view;
                break;
            case 1:
                yfc yfcVar2 = new yfc(context, 6, 0, false);
                yfcVar2.setSelfAsSavedMessages(true);
                yfcVar = yfcVar2;
                break;
            case 2:
                String M0 = ve6.M0(2131750689, null);
                ysbVar = ((e) mh4Var).resourceProvider;
                ?? xu3Var = new xu3(this.d, (vra) mh4Var.fragmentView, M0, false, 12, ysbVar);
                mh4Var.L = xu3Var;
                xu3Var.r = false;
                xu3Var.s = true;
                uu3 uu3Var = xu3Var.b;
                uu3Var.getEditText().setEmojiColor(Integer.valueOf(mh4Var.getThemedColor(ctb.Fi)));
                uu3Var.setEmojiViewCacheType(25);
                uu3Var.setText(mh4Var.x);
                i2 = ((e) mh4Var).currentAccount;
                vl.r(i2, mh4Var.y);
                gv3 editText = uu3Var.getEditText();
                editText.addTextChangedListener(new fi());
                editText.addTextChangedListener(new b7(this, (byte) 23));
                editText.setPadding(gl.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                uu3Var.getEditText().setImeOptions(268435462);
                yfcVar = xu3Var;
                break;
            case 3:
                yfcVar = new oha(context, (mm9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (ve6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, uxe.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (ve6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (ve6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = ve6.a0;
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
                frameLayout.addView(textView, uxe.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                yfcVar = frameLayout;
                break;
            case 5:
                yc ycVar = new yc(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                ycVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                ycVar.addView((View) imageView2, uxe.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new ri3(ycVar, (byte) 13));
                view = ycVar;
                yfcVar = view;
                break;
            case 6:
            default:
                yfcVar = new lqb(context);
                break;
            case 7:
                i5 = ((e) mh4Var).currentAccount;
                yfcVar = new ih4(this, this.d, mh4Var, i5, mh4Var.r.a);
                break;
            case 8:
                yfcVar = new tg4(context);
                break;
            case 9:
                yfcVar = new ah4(mh4Var, context);
                break;
            case 10:
                Activity parentActivity = mh4Var.getParentActivity();
                i6 = ((e) mh4Var).currentAccount;
                ysbVar2 = ((e) mh4Var).resourceProvider;
                yfcVar = new m88(2, i6, ysbVar2, parentActivity);
                break;
            case 11:
                ysbVar3 = ((e) mh4Var).resourceProvider;
                yfcVar = new bh4(context, ysbVar3);
                break;
        }
        return new yc9(yfcVar);
    }

    @Override
    public final void y(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 2 && i == 9) {
            mh4 mh4Var = this.e;
            ((ah4) yc9Var.a).e(gm.cloneSpans(mh4Var.x, -1, mh4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(yc9 yc9Var) {
        if (yc9Var.f == 2) {
            xu3 xu3Var = (xu3) yc9Var.a;
            xu3Var.b.m(true);
            xu3Var.b.l();
        }
    }
}
