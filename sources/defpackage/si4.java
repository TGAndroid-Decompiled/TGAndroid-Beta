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
public final class si4 extends na {
    public final Context d;
    public final vi4 e;

    public si4(vi4 vi4Var, Context context) {
        this.e = vi4Var;
        this.d = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        mi4 mi4Var = (mi4) this.e.Q.get(i);
        if (mi4Var == null) {
            return 3;
        }
        return mi4Var.a;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        vi4 vi4Var = this.e;
        ArrayList arrayList = vi4Var.Q;
        mi4 mi4Var = (mi4) arrayList.get(i);
        if (mi4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((mi4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = ef9Var.f;
            View view = ef9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((atb) view).setText(mi4Var.d);
                                return;
                            case 7:
                                ((pi4) view).e(mi4Var.m, z);
                                return;
                            case 8:
                                di4 di4Var = (di4) view;
                                if (di4Var.c != z) {
                                    di4Var.c = z;
                                    di4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                ki4 ki4Var = (ki4) view;
                                vi4Var.J = ki4Var;
                                ki4Var.e(um.cloneSpans(vi4Var.x, -1, ki4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                ki4 ki4Var2 = vi4Var.J;
                                if (vi4Var.getUserConfig().p()) {
                                    i7 = vi4Var.F;
                                }
                                ki4Var2.d(i7, false);
                                vi4Var.J.setText(fg6.M0(2131750575, null));
                                return;
                            case 10:
                                sa8 sa8Var = (sa8) view;
                                sa8Var.setCloseAsLock(!vi4Var.getUserConfig().p());
                                if (vi4Var.getUserConfig().p()) {
                                    i7 = vi4Var.F;
                                }
                                sa8Var.a(i7, false);
                                sa8Var.setOnColorClick(new yy1(this, sa8Var, (byte) 21));
                                return;
                            case 11:
                                li4 li4Var = (li4) view;
                                vi4Var.K = li4Var;
                                li4Var.setText(mi4Var.d);
                                gj gjVar = li4Var.r;
                                gjVar.setText(mi4Var.e);
                                gjVar.setOnClickListener(mi4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    bi4 bi4Var = (bi4) view;
                    boolean z3 = mi4Var.l;
                    ImageView imageView = bi4Var.a;
                    TextView textView = bi4Var.b;
                    if (z3) {
                        i2 = svb.q7;
                    } else {
                        i2 = svb.o6;
                    }
                    qwb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = svb.p7;
                    } else {
                        i3 = svb.q6;
                    }
                    qwb.X(textView, i3, null);
                    int i8 = mi4Var.k;
                    String str = mi4Var.d;
                    ImageView imageView2 = bi4Var.a;
                    if (!fg6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (fg6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = ul.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = ul.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = bi4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        bi4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (bi4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = ul.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(n63.h).start();
                        } else {
                            if (z2) {
                                f2 = ul.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    bi4Var.d = z;
                    bi4Var.setWillNotDraw(!z);
                    bi4Var.c = i8;
                    return;
                }
                ric ricVar = (ric) view;
                String str2 = mi4Var.i;
                if (str2 != null) {
                    ricVar.d(str2, mi4Var.d, null, z);
                    return;
                }
                long j = mi4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = vi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = fg6.M0(2131753142, null);
                        } else if (X1.contact) {
                            M02 = fg6.M0(2131750750, null);
                        } else {
                            M02 = fg6.M0(2131750677, null);
                        }
                        ricVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = vi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (se2.Y(M03)) {
                        M0 = fg6.M0(2131751948, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = se2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = fg6.H(',', "Subscribers", i9);
                        } else {
                            M0 = fg6.H(',', "Members", i9);
                        }
                    } else if (!se2.t0(M03)) {
                        if (se2.T(M03) && !M03.megagroup) {
                            M0 = fg6.M0(2131752292, null);
                        } else {
                            M0 = fg6.M0(2131748385, null);
                        }
                    } else if (se2.T(M03) && !M03.megagroup) {
                        M0 = fg6.M0(2131752281, null);
                    } else {
                        M0 = fg6.M0(2131748382, null);
                    }
                    ricVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            vj5 vj5Var = (vj5) view;
            boolean z4 = mi4Var.f;
            String str3 = mi4Var.d;
            if (z4) {
                vj5Var.setText(vi4.E0(0, str3, false));
            } else {
                vj5Var.setText(str3);
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        int i2;
        ric ricVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        nvb nvbVar2;
        nvb nvbVar3;
        Context context = this.d;
        vi4 vi4Var = this.e;
        switch (i) {
            case 0:
                view = new vj5(context, 22);
                ricVar = view;
                break;
            case 1:
                ric ricVar2 = new ric(context, 6, 0, false);
                ricVar2.setSelfAsSavedMessages(true);
                ricVar = ricVar2;
                break;
            case 2:
                String M0 = fg6.M0(2131750690, null);
                nvbVar = ((e) vi4Var).resourceProvider;
                ?? wv3Var = new wv3(this.d, (kua) vi4Var.fragmentView, M0, false, 12, nvbVar);
                vi4Var.L = wv3Var;
                wv3Var.r = false;
                wv3Var.s = true;
                tv3 tv3Var = wv3Var.b;
                tv3Var.getEditText().setEmojiColor(Integer.valueOf(vi4Var.getThemedColor(svb.Di)));
                tv3Var.setEmojiViewCacheType(25);
                tv3Var.setText(vi4Var.x);
                i2 = ((e) vi4Var).currentAccount;
                jm.r(i2, vi4Var.y);
                fw3 editText = tv3Var.getEditText();
                editText.addTextChangedListener(new ui());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(ul.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                tv3Var.getEditText().setImeOptions(268435462);
                ricVar = wv3Var;
                break;
            case 3:
                ricVar = new xja(context, (to9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (fg6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, n0f.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (fg6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (fg6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = fg6.a0;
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
                frameLayout.addView(textView, n0f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                ricVar = frameLayout;
                break;
            case 5:
                ld ldVar = new ld(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                ldVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                ldVar.addView((View) imageView2, n0f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new qj3(ldVar, (byte) 13));
                view = ldVar;
                ricVar = view;
                break;
            case 6:
            default:
                ricVar = new atb(context);
                break;
            case 7:
                i5 = ((e) vi4Var).currentAccount;
                ricVar = new ri4(this, this.d, vi4Var, i5, vi4Var.r.a);
                break;
            case 8:
                ricVar = new di4(context);
                break;
            case 9:
                ricVar = new ki4(vi4Var, context);
                break;
            case 10:
                Activity parentActivity = vi4Var.getParentActivity();
                i6 = ((e) vi4Var).currentAccount;
                nvbVar2 = ((e) vi4Var).resourceProvider;
                ricVar = new sa8(2, i6, nvbVar2, parentActivity);
                break;
            case 11:
                nvbVar3 = ((e) vi4Var).resourceProvider;
                ricVar = new li4(context, nvbVar3);
                break;
        }
        return new ef9(ricVar);
    }

    @Override
    public final void y(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 2 && i == 9) {
            vi4 vi4Var = this.e;
            ((ki4) ef9Var.a).e(um.cloneSpans(vi4Var.x, -1, vi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(ef9 ef9Var) {
        if (ef9Var.f == 2) {
            wv3 wv3Var = (wv3) ef9Var.a;
            wv3Var.b.m(true);
            wv3Var.b.l();
        }
    }
}
