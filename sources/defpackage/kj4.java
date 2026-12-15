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
public final class kj4 extends oa {
    public final Context d;
    public final nj4 e;

    public kj4(nj4 nj4Var, Context context) {
        this.e = nj4Var;
        this.d = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        ej4 ej4Var = (ej4) this.e.Q.get(i);
        if (ej4Var == null) {
            return 3;
        }
        return ej4Var.a;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        nj4 nj4Var = this.e;
        ArrayList arrayList = nj4Var.Q;
        ej4 ej4Var = (ej4) arrayList.get(i);
        if (ej4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((ej4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = fh9Var.f;
            View view = fh9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((ovb) view).setText(ej4Var.d);
                                return;
                            case 7:
                                ((hj4) view).e(ej4Var.m, z);
                                return;
                            case 8:
                                wi4 wi4Var = (wi4) view;
                                if (wi4Var.c != z) {
                                    wi4Var.c = z;
                                    wi4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                cj4 cj4Var = (cj4) view;
                                nj4Var.J = cj4Var;
                                cj4Var.e(bn.cloneSpans(nj4Var.x, -1, cj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                cj4 cj4Var2 = nj4Var.J;
                                if (nj4Var.getUserConfig().p()) {
                                    i7 = nj4Var.F;
                                }
                                cj4Var2.d(i7, false);
                                nj4Var.J.setText(ii6.M0(2131750576, null));
                                return;
                            case 10:
                                uc8 uc8Var = (uc8) view;
                                uc8Var.setCloseAsLock(!nj4Var.getUserConfig().p());
                                if (nj4Var.getUserConfig().p()) {
                                    i7 = nj4Var.F;
                                }
                                uc8Var.a(i7, false);
                                uc8Var.setOnColorClick(new ux1(this, uc8Var, (byte) 22));
                                return;
                            case 11:
                                dj4 dj4Var = (dj4) view;
                                nj4Var.K = dj4Var;
                                dj4Var.setText(ej4Var.d);
                                mj mjVar = dj4Var.r;
                                mjVar.setText(ej4Var.e);
                                mjVar.setOnClickListener(ej4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    ui4 ui4Var = (ui4) view;
                    boolean z3 = ej4Var.l;
                    ImageView imageView = ui4Var.a;
                    TextView textView = ui4Var.b;
                    if (z3) {
                        i2 = eyb.k7;
                    } else {
                        i2 = eyb.i6;
                    }
                    gzb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = eyb.j7;
                    } else {
                        i3 = eyb.k6;
                    }
                    gzb.X(textView, i3, null);
                    int i8 = ej4Var.k;
                    String str = ej4Var.d;
                    ImageView imageView2 = ui4Var.a;
                    if (!ii6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (ii6.a0) {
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
                    Boolean bool = ui4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        ui4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (ui4Var.c == i8) {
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
                    ui4Var.d = z;
                    ui4Var.setWillNotDraw(!z);
                    ui4Var.c = i8;
                    return;
                }
                clc clcVar = (clc) view;
                String str2 = ej4Var.i;
                if (str2 != null) {
                    clcVar.d(str2, ej4Var.d, null, z);
                    return;
                }
                long j = ej4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = nj4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = ii6.M0(2131753143, null);
                        } else if (X1.contact) {
                            M02 = ii6.M0(2131750751, null);
                        } else {
                            M02 = ii6.M0(2131750678, null);
                        }
                        clcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = nj4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (bf2.Y(M03)) {
                        M0 = ii6.M0(2131751949, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = bf2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = ii6.H(',', "Subscribers", i9);
                        } else {
                            M0 = ii6.H(',', "Members", i9);
                        }
                    } else if (!bf2.t0(M03)) {
                        if (bf2.T(M03) && !M03.megagroup) {
                            M0 = ii6.M0(2131752293, null);
                        } else {
                            M0 = ii6.M0(2131748359, null);
                        }
                    } else if (bf2.T(M03) && !M03.megagroup) {
                        M0 = ii6.M0(2131752282, null);
                    } else {
                        M0 = ii6.M0(2131748356, null);
                    }
                    clcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            wl5 wl5Var = (wl5) view;
            boolean z4 = ej4Var.f;
            String str3 = ej4Var.d;
            if (z4) {
                wl5Var.setText(nj4.F0(0, str3, false));
            } else {
                wl5Var.setText(str3);
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ayb aybVar;
        int i2;
        clc clcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        ayb aybVar2;
        ayb aybVar3;
        Context context = this.d;
        nj4 nj4Var = this.e;
        switch (i) {
            case 0:
                view = new wl5(context, 22);
                clcVar = view;
                break;
            case 1:
                clc clcVar2 = new clc(context, 6, 0, false);
                clcVar2.setSelfAsSavedMessages(true);
                clcVar = clcVar2;
                break;
            case 2:
                String M0 = ii6.M0(2131750691, null);
                aybVar = ((e) nj4Var).resourceProvider;
                ?? pw3Var = new pw3(this.d, (nwa) nj4Var.fragmentView, M0, false, 12, aybVar);
                nj4Var.L = pw3Var;
                pw3Var.r = false;
                pw3Var.s = true;
                mw3 mw3Var = pw3Var.b;
                mw3Var.getEditText().setEmojiColor(Integer.valueOf(nj4Var.getThemedColor(eyb.xi)));
                mw3Var.setEmojiViewCacheType(25);
                mw3Var.setText(nj4Var.x);
                i2 = ((e) nj4Var).currentAccount;
                qm.r(i2, nj4Var.y);
                yw3 editText = mw3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                mw3Var.getEditText().setImeOptions(268435462);
                clcVar = pw3Var;
                break;
            case 3:
                clcVar = new ama(context, (qs9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (ii6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, j3f.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (ii6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (ii6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = ii6.a0;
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
                frameLayout.addView(textView, j3f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                clcVar = frameLayout;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                kdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                kdVar.addView((View) imageView2, j3f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vh3(kdVar, (byte) 14));
                view = kdVar;
                clcVar = view;
                break;
            case 6:
            default:
                clcVar = new ovb(context);
                break;
            case 7:
                i5 = ((e) nj4Var).currentAccount;
                clcVar = new jj4(this, this.d, nj4Var, i5, nj4Var.r.a);
                break;
            case 8:
                clcVar = new wi4(context);
                break;
            case 9:
                clcVar = new cj4(nj4Var, context);
                break;
            case 10:
                Activity parentActivity = nj4Var.getParentActivity();
                i6 = ((e) nj4Var).currentAccount;
                aybVar2 = ((e) nj4Var).resourceProvider;
                clcVar = new uc8(2, i6, aybVar2, parentActivity);
                break;
            case 11:
                aybVar3 = ((e) nj4Var).resourceProvider;
                clcVar = new dj4(context, aybVar3);
                break;
        }
        return new fh9(clcVar);
    }

    @Override
    public final void y(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i != 2 && i == 9) {
            nj4 nj4Var = this.e;
            ((cj4) fh9Var.a).e(bn.cloneSpans(nj4Var.x, -1, nj4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(fh9 fh9Var) {
        if (fh9Var.f == 2) {
            pw3 pw3Var = (pw3) fh9Var.a;
            pw3Var.b.m(true);
            pw3Var.b.l();
        }
    }
}
