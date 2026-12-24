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
public final class do4 extends oa {
    public final Context d;
    public final go4 e;

    public do4(go4 go4Var, Context context) {
        this.e = go4Var;
        this.d = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        yn4 yn4Var = (yn4) this.e.T.get(i);
        if (yn4Var == null) {
            return 3;
        }
        return yn4Var.a;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        go4 go4Var = this.e;
        ArrayList arrayList = go4Var.T;
        yn4 yn4Var = (yn4) arrayList.get(i);
        if (yn4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((yn4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = vp9Var.f;
            View view = vp9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((s5c) view).setText(yn4Var.d);
                                return;
                            case 7:
                                ((ao4) view).e(yn4Var.m, z);
                                return;
                            case 8:
                                pn4 pn4Var = (pn4) view;
                                if (pn4Var.c != z) {
                                    pn4Var.c = z;
                                    pn4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                wn4 wn4Var = (wn4) view;
                                go4Var.M = wn4Var;
                                wn4Var.e(co.cloneSpans(go4Var.x, -1, wn4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                wn4 wn4Var2 = go4Var.M;
                                if (go4Var.getUserConfig().p()) {
                                    i7 = go4Var.I;
                                }
                                wn4Var2.d(i7, false);
                                go4Var.M.setText(xo6.M0(2131750540, null));
                                return;
                            case 10:
                                zk8 zk8Var = (zk8) view;
                                zk8Var.setCloseAsLock(!go4Var.getUserConfig().p());
                                if (go4Var.getUserConfig().p()) {
                                    i7 = go4Var.I;
                                }
                                zk8Var.a(i7, false);
                                zk8Var.setOnColorClick(new ww1(this, zk8Var, (byte) 24));
                                return;
                            case 11:
                                xn4 xn4Var = (xn4) view;
                                go4Var.N = xn4Var;
                                xn4Var.setText(yn4Var.d);
                                nk nkVar = xn4Var.r;
                                nkVar.setText(yn4Var.e);
                                nkVar.setOnClickListener(yn4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    nn4 nn4Var = (nn4) view;
                    boolean z3 = yn4Var.l;
                    ImageView imageView = nn4Var.a;
                    TextView textView = nn4Var.b;
                    if (z3) {
                        i2 = l8c.k7;
                    } else {
                        i2 = l8c.i6;
                    }
                    n9c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = l8c.j7;
                    } else {
                        i3 = l8c.k6;
                    }
                    n9c.X(textView, i3, null);
                    int i8 = yn4Var.k;
                    String str = yn4Var.d;
                    ImageView imageView2 = nn4Var.a;
                    if (!xo6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (xo6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = cn.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = cn.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = nn4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        nn4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (nn4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = cn.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(m93.h).start();
                        } else {
                            if (z2) {
                                f2 = cn.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    nn4Var.d = z;
                    nn4Var.setWillNotDraw(!z);
                    nn4Var.c = i8;
                    return;
                }
                ewc ewcVar = (ewc) view;
                String str2 = yn4Var.i;
                if (str2 != null) {
                    ewcVar.d(str2, yn4Var.d, null, z);
                    return;
                }
                long j = yn4Var.h;
                if (j > 0) {
                    TLRPC.User a2 = go4Var.getMessagesController().a2(Long.valueOf(j));
                    if (a2 != null) {
                        if (a2.bot) {
                            M02 = xo6.M0(2131753111, null);
                        } else if (a2.contact) {
                            M02 = xo6.M0(2131750715, null);
                        } else {
                            M02 = xo6.M0(2131750642, null);
                        }
                        ewcVar.d(a2, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat N0 = go4Var.getMessagesController().N0(Long.valueOf(-j));
                if (N0 != null) {
                    if (hh2.Y(N0)) {
                        M0 = xo6.M0(2131751913, null);
                    } else if (N0.participants_count != 0) {
                        boolean V = hh2.V(N0);
                        int i9 = N0.participants_count;
                        if (V) {
                            M0 = xo6.H(',', "Subscribers", i9);
                        } else {
                            M0 = xo6.H(',', "Members", i9);
                        }
                    } else if (!hh2.t0(N0)) {
                        if (hh2.T(N0) && !N0.megagroup) {
                            M0 = xo6.M0(2131752258, null);
                        } else {
                            M0 = xo6.M0(2131748277, null);
                        }
                    } else if (hh2.T(N0) && !N0.megagroup) {
                        M0 = xo6.M0(2131752247, null);
                    } else {
                        M0 = xo6.M0(2131748274, null);
                    }
                    ewcVar.d(N0, null, M0, z);
                    return;
                }
                return;
            }
            xr5 xr5Var = (xr5) view;
            boolean z4 = yn4Var.f;
            String str3 = yn4Var.d;
            if (z4) {
                xr5Var.setText(go4.M0(0, str3, false));
            } else {
                xr5Var.setText(str3);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        int i2;
        ewc ewcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        h8c h8cVar2;
        h8c h8cVar3;
        Context context = this.d;
        go4 go4Var = this.e;
        switch (i) {
            case 0:
                view = new xr5(context, 22);
                ewcVar = view;
                break;
            case 1:
                ewc ewcVar2 = new ewc(context, 6, 0, false);
                ewcVar2.setSelfAsSavedMessages(true);
                ewcVar = ewcVar2;
                break;
            case 2:
                String M0 = xo6.M0(2131750655, null);
                h8cVar = ((e) go4Var).resourceProvider;
                ?? k04Var = new k04(this.d, (i6b) go4Var.fragmentView, M0, false, 12, h8cVar);
                go4Var.O = k04Var;
                k04Var.r = false;
                k04Var.s = true;
                h04 h04Var = k04Var.b;
                h04Var.getEditText().setEmojiColor(Integer.valueOf(go4Var.getThemedColor(l8c.xi)));
                h04Var.setEmojiViewCacheType(25);
                h04Var.setText(go4Var.x);
                i2 = ((e) go4Var).currentAccount;
                rn.r(i2, go4Var.y);
                t04 editText = h04Var.getEditText();
                editText.addTextChangedListener(new bk());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(cn.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                h04Var.getEditText().setImeOptions(268435462);
                ewcVar = k04Var;
                break;
            case 3:
                ewcVar = new qva(context, (dg9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (xo6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, mgf.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (xo6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (xo6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = xo6.a0;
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
                frameLayout.addView(textView, mgf.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                ewcVar = frameLayout;
                break;
            case 5:
                me meVar = new me(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                meVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                meVar.addView((View) imageView2, mgf.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new xk3(meVar, (byte) 15));
                view = meVar;
                ewcVar = view;
                break;
            case 6:
            default:
                ewcVar = new s5c(context);
                break;
            case 7:
                i5 = ((e) go4Var).currentAccount;
                ewcVar = new co4(this, this.d, go4Var, i5, go4Var.r.a);
                break;
            case 8:
                ewcVar = new pn4(context);
                break;
            case 9:
                ewcVar = new wn4(go4Var, context);
                break;
            case 10:
                Activity parentActivity = go4Var.getParentActivity();
                i6 = ((e) go4Var).currentAccount;
                h8cVar2 = ((e) go4Var).resourceProvider;
                ewcVar = new zk8(2, i6, h8cVar2, parentActivity);
                break;
            case 11:
                h8cVar3 = ((e) go4Var).resourceProvider;
                ewcVar = new xn4(context, h8cVar3);
                break;
        }
        return new vp9(ewcVar);
    }

    @Override
    public final void y(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 2 && i == 9) {
            go4 go4Var = this.e;
            ((wn4) vp9Var.a).e(co.cloneSpans(go4Var.x, -1, go4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(vp9 vp9Var) {
        if (vp9Var.f == 2) {
            k04 k04Var = (k04) vp9Var.a;
            k04Var.b.m(true);
            k04Var.b.l();
        }
    }
}
