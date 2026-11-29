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
public final class og4 extends la {
    public final Context d;
    public final rg4 e;

    public og4(rg4 rg4Var, Context context) {
        this.e = rg4Var;
        this.d = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        ig4 ig4Var = (ig4) this.e.Q.get(i);
        if (ig4Var == null) {
            return 3;
        }
        return ig4Var.a;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        rg4 rg4Var = this.e;
        ArrayList arrayList = rg4Var.Q;
        ig4 ig4Var = (ig4) arrayList.get(i);
        if (ig4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((ig4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = xa9Var.f;
            View view = xa9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((job) view).setText(ig4Var.d);
                                return;
                            case 7:
                                ((lg4) view).e(ig4Var.m, z);
                                return;
                            case 8:
                                ag4 ag4Var = (ag4) view;
                                if (ag4Var.c != z) {
                                    ag4Var.c = z;
                                    ag4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                gg4 gg4Var = (gg4) view;
                                rg4Var.J = gg4Var;
                                gg4Var.e(hn.cloneSpans(rg4Var.x, -1, gg4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                gg4 gg4Var2 = rg4Var.J;
                                if (rg4Var.getUserConfig().p()) {
                                    i7 = rg4Var.F;
                                }
                                gg4Var2.d(i7, false);
                                rg4Var.J.setText(nd6.M0(2131750550, null));
                                return;
                            case 10:
                                l68 l68Var = (l68) view;
                                l68Var.setCloseAsLock(!rg4Var.getUserConfig().p());
                                if (rg4Var.getUserConfig().p()) {
                                    i7 = rg4Var.F;
                                }
                                l68Var.a(i7, false);
                                l68Var.setOnColorClick(new ox1(this, l68Var, (byte) 22));
                                return;
                            case 11:
                                hg4 hg4Var = (hg4) view;
                                rg4Var.K = hg4Var;
                                hg4Var.setText(ig4Var.d);
                                sj sjVar = hg4Var.r;
                                sjVar.setText(ig4Var.e);
                                sjVar.setOnClickListener(ig4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    yf4 yf4Var = (yf4) view;
                    boolean z3 = ig4Var.l;
                    ImageView imageView = yf4Var.a;
                    TextView textView = yf4Var.b;
                    if (z3) {
                        i2 = brb.q7;
                    } else {
                        i2 = brb.o6;
                    }
                    asb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = brb.p7;
                    } else {
                        i3 = brb.q6;
                    }
                    asb.X(textView, i3, null);
                    int i8 = ig4Var.k;
                    String str = ig4Var.d;
                    ImageView imageView2 = yf4Var.a;
                    if (!nd6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (nd6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = hm.L(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = hm.L(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = yf4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        yf4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (yf4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = hm.L(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(r53.h).start();
                        } else {
                            if (z2) {
                                f2 = hm.L(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    yf4Var.d = z;
                    yf4Var.setWillNotDraw(!z);
                    yf4Var.c = i8;
                    return;
                }
                xdc xdcVar = (xdc) view;
                String str2 = ig4Var.i;
                if (str2 != null) {
                    xdcVar.d(str2, ig4Var.d, null, z);
                    return;
                }
                long j = ig4Var.h;
                if (j > 0) {
                    TLRPC.User Y1 = rg4Var.getMessagesController().Y1(Long.valueOf(j));
                    if (Y1 != null) {
                        if (Y1.bot) {
                            M02 = nd6.M0(2131753117, null);
                        } else if (Y1.contact) {
                            M02 = nd6.M0(2131750725, null);
                        } else {
                            M02 = nd6.M0(2131750652, null);
                        }
                        xdcVar.d(Y1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat N0 = rg4Var.getMessagesController().N0(Long.valueOf(-j));
                if (N0 != null) {
                    if (de2.Y(N0)) {
                        M0 = nd6.M0(2131751923, null);
                    } else if (N0.participants_count != 0) {
                        boolean V = de2.V(N0);
                        int i9 = N0.participants_count;
                        if (V) {
                            M0 = nd6.H(',', "Subscribers", i9);
                        } else {
                            M0 = nd6.H(',', "Members", i9);
                        }
                    } else if (!de2.t0(N0)) {
                        if (de2.T(N0) && !N0.megagroup) {
                            M0 = nd6.M0(2131752267, null);
                        } else {
                            M0 = nd6.M0(2131748363, null);
                        }
                    } else if (de2.T(N0) && !N0.megagroup) {
                        M0 = nd6.M0(2131752256, null);
                    } else {
                        M0 = nd6.M0(2131748360, null);
                    }
                    xdcVar.d(N0, null, M0, z);
                    return;
                }
                return;
            }
            fh5 fh5Var = (fh5) view;
            boolean z4 = ig4Var.f;
            String str3 = ig4Var.d;
            if (z4) {
                fh5Var.setText(rg4.E0(0, str3, false));
            } else {
                fh5Var.setText(str3);
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar;
        int i2;
        xdc xdcVar;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        wqb wqbVar2;
        wqb wqbVar3;
        int i7 = 24;
        Context context = this.d;
        rg4 rg4Var = this.e;
        switch (i) {
            case 0:
                xdcVar = new fh5(context, 22);
                break;
            case 1:
                xdc xdcVar2 = new xdc(context, 6, 0, false);
                xdcVar2.setSelfAsSavedMessages(true);
                xdcVar = xdcVar2;
                break;
            case 2:
                String M0 = nd6.M0(2131750665, null);
                wqbVar = ((e) rg4Var).resourceProvider;
                ?? xu3Var = new xu3(this.d, (rpa) rg4Var.fragmentView, M0, false, 12, wqbVar);
                rg4Var.L = xu3Var;
                xu3Var.r = false;
                xu3Var.s = true;
                uu3 uu3Var = xu3Var.b;
                uu3Var.getEditText().setEmojiColor(Integer.valueOf(rg4Var.getThemedColor(brb.Fi)));
                uu3Var.setEmojiViewCacheType(25);
                uu3Var.setText(rg4Var.x);
                i2 = ((e) rg4Var).currentAccount;
                wm.r(i2, rg4Var.y);
                gv3 editText = uu3Var.getEditText();
                editText.addTextChangedListener(new gj());
                editText.addTextChangedListener(new b7(this, (byte) 24));
                editText.setPadding(hm.L(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                uu3Var.getEditText().setImeOptions(268435462);
                xdcVar = xu3Var;
                break;
            case 3:
                xdcVar = new kfa(context, (mk9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i8 = 3;
                if (nd6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, dve.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                if (nd6.a0) {
                    i4 = 24;
                    i7 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i7, 0);
                if (nd6.a0) {
                    i8 = 5;
                }
                textView.setGravity(i8);
                boolean z = nd6.a0;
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
                frameLayout.addView(textView, dve.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                xdcVar = frameLayout;
                break;
            case 5:
                zd zdVar = new zd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                zdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                zdVar.addView((View) imageView2, dve.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new jg3(zdVar, (byte) 14));
                xdcVar = zdVar;
                break;
            case 6:
            default:
                xdcVar = new job(context);
                break;
            case 7:
                i5 = ((e) rg4Var).currentAccount;
                xdcVar = new ng4(this, this.d, rg4Var, i5, rg4Var.r.a);
                break;
            case 8:
                xdcVar = new ag4(context);
                break;
            case 9:
                xdcVar = new gg4(rg4Var, context);
                break;
            case 10:
                Activity parentActivity = rg4Var.getParentActivity();
                i6 = ((e) rg4Var).currentAccount;
                wqbVar2 = ((e) rg4Var).resourceProvider;
                xdcVar = new l68(2, i6, wqbVar2, parentActivity);
                break;
            case 11:
                wqbVar3 = ((e) rg4Var).resourceProvider;
                xdcVar = new hg4(context, wqbVar3);
                break;
        }
        return new xa9(xdcVar);
    }

    @Override
    public final void y(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 2 && i == 9) {
            rg4 rg4Var = this.e;
            ((gg4) xa9Var.a).e(hn.cloneSpans(rg4Var.x, -1, rg4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(xa9 xa9Var) {
        if (xa9Var.f == 2) {
            xu3 xu3Var = (xu3) xa9Var.a;
            xu3Var.b.k(true);
            xu3Var.b.d();
        }
    }
}
