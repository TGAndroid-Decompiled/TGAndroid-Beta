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
public final class vi4 extends na {
    public final Context d;
    public final yi4 e;

    public vi4(yi4 yi4Var, Context context) {
        this.e = yi4Var;
        this.d = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        oi4 oi4Var = (oi4) this.e.Q.get(i);
        if (oi4Var == null) {
            return 3;
        }
        return oi4Var.a;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        yi4 yi4Var = this.e;
        ArrayList arrayList = yi4Var.Q;
        oi4 oi4Var = (oi4) arrayList.get(i);
        if (oi4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((oi4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = zf9Var.f;
            View view = zf9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((rtb) view).setText(oi4Var.d);
                                return;
                            case 7:
                                ((si4) view).e(oi4Var.m, z);
                                return;
                            case 8:
                                gi4 gi4Var = (gi4) view;
                                if (gi4Var.c != z) {
                                    gi4Var.c = z;
                                    gi4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                mi4 mi4Var = (mi4) view;
                                yi4Var.J = mi4Var;
                                mi4Var.e(an.cloneSpans(yi4Var.x, -1, mi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                mi4 mi4Var2 = yi4Var.J;
                                if (yi4Var.getUserConfig().p()) {
                                    i7 = yi4Var.F;
                                }
                                mi4Var2.d(i7, false);
                                yi4Var.J.setText(jh6.M0(2131750576, null));
                                return;
                            case 10:
                                ob8 ob8Var = (ob8) view;
                                ob8Var.setCloseAsLock(!yi4Var.getUserConfig().p());
                                if (yi4Var.getUserConfig().p()) {
                                    i7 = yi4Var.F;
                                }
                                ob8Var.a(i7, false);
                                ob8Var.setOnColorClick(new tx1(this, ob8Var, (byte) 22));
                                return;
                            case 11:
                                ni4 ni4Var = (ni4) view;
                                yi4Var.K = ni4Var;
                                ni4Var.setText(oi4Var.d);
                                lj ljVar = ni4Var.r;
                                ljVar.setText(oi4Var.e);
                                ljVar.setOnClickListener(oi4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    ei4 ei4Var = (ei4) view;
                    boolean z3 = oi4Var.l;
                    ImageView imageView = ei4Var.a;
                    TextView textView = ei4Var.b;
                    if (z3) {
                        i2 = jwb.q7;
                    } else {
                        i2 = jwb.o6;
                    }
                    hxb.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = jwb.p7;
                    } else {
                        i3 = jwb.q6;
                    }
                    hxb.X(textView, i3, null);
                    int i8 = oi4Var.k;
                    String str = oi4Var.d;
                    ImageView imageView2 = ei4Var.a;
                    if (!jh6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (jh6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = am.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = am.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = ei4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        ei4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (ei4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = am.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(r63.h).start();
                        } else {
                            if (z2) {
                                f2 = am.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    ei4Var.d = z;
                    ei4Var.setWillNotDraw(!z);
                    ei4Var.c = i8;
                    return;
                }
                ajc ajcVar = (ajc) view;
                String str2 = oi4Var.i;
                if (str2 != null) {
                    ajcVar.d(str2, oi4Var.d, null, z);
                    return;
                }
                long j = oi4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = yi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.bot) {
                            M02 = jh6.M0(2131753143, null);
                        } else if (X1.contact) {
                            M02 = jh6.M0(2131750751, null);
                        } else {
                            M02 = jh6.M0(2131750678, null);
                        }
                        ajcVar.d(X1, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M03 = yi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M03 != null) {
                    if (ve2.Y(M03)) {
                        M0 = jh6.M0(2131751949, null);
                    } else if (M03.participants_count != 0) {
                        boolean V = ve2.V(M03);
                        int i9 = M03.participants_count;
                        if (V) {
                            M0 = jh6.H(',', "Subscribers", i9);
                        } else {
                            M0 = jh6.H(',', "Members", i9);
                        }
                    } else if (!ve2.t0(M03)) {
                        if (ve2.T(M03) && !M03.megagroup) {
                            M0 = jh6.M0(2131752293, null);
                        } else {
                            M0 = jh6.M0(2131748368, null);
                        }
                    } else if (ve2.T(M03) && !M03.megagroup) {
                        M0 = jh6.M0(2131752282, null);
                    } else {
                        M0 = jh6.M0(2131748365, null);
                    }
                    ajcVar.d(M03, null, M0, z);
                    return;
                }
                return;
            }
            yk5 yk5Var = (yk5) view;
            boolean z4 = oi4Var.f;
            String str3 = oi4Var.d;
            if (z4) {
                yk5Var.setText(yi4.F0(0, str3, false));
            } else {
                yk5Var.setText(str3);
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ewb ewbVar;
        int i2;
        ajc ajcVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        ewb ewbVar2;
        ewb ewbVar3;
        Context context = this.d;
        yi4 yi4Var = this.e;
        switch (i) {
            case 0:
                view = new yk5(context, 22);
                ajcVar = view;
                break;
            case 1:
                ajc ajcVar2 = new ajc(context, 6, 0, false);
                ajcVar2.setSelfAsSavedMessages(true);
                ajcVar = ajcVar2;
                break;
            case 2:
                String M0 = jh6.M0(2131750691, null);
                ewbVar = ((e) yi4Var).resourceProvider;
                ?? yv3Var = new yv3(this.d, (bva) yi4Var.fragmentView, M0, false, 12, ewbVar);
                yi4Var.L = yv3Var;
                yv3Var.r = false;
                yv3Var.s = true;
                vv3 vv3Var = yv3Var.b;
                vv3Var.getEditText().setEmojiColor(Integer.valueOf(yi4Var.getThemedColor(jwb.Di)));
                vv3Var.setEmojiViewCacheType(25);
                vv3Var.setText(yi4Var.x);
                i2 = ((e) yi4Var).currentAccount;
                pm.r(i2, yi4Var.y);
                hw3 editText = vv3Var.getEditText();
                editText.addTextChangedListener(new zi());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(am.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                vv3Var.getEditText().setImeOptions(268435462);
                ajcVar = yv3Var;
                break;
            case 3:
                ajcVar = new mka(context, (gp9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (jh6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, b1f.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (jh6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (jh6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = jh6.a0;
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
                frameLayout.addView(textView, b1f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                ajcVar = frameLayout;
                break;
            case 5:
                jd jdVar = new jd(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                jdVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                jdVar.addView((View) imageView2, b1f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new jh3(jdVar, (byte) 14));
                view = jdVar;
                ajcVar = view;
                break;
            case 6:
            default:
                ajcVar = new rtb(context);
                break;
            case 7:
                i5 = ((e) yi4Var).currentAccount;
                ajcVar = new ui4(this, this.d, yi4Var, i5, yi4Var.r.a);
                break;
            case 8:
                ajcVar = new gi4(context);
                break;
            case 9:
                ajcVar = new mi4(yi4Var, context);
                break;
            case 10:
                Activity parentActivity = yi4Var.getParentActivity();
                i6 = ((e) yi4Var).currentAccount;
                ewbVar2 = ((e) yi4Var).resourceProvider;
                ajcVar = new ob8(2, i6, ewbVar2, parentActivity);
                break;
            case 11:
                ewbVar3 = ((e) yi4Var).resourceProvider;
                ajcVar = new ni4(context, ewbVar3);
                break;
        }
        return new zf9(ajcVar);
    }

    @Override
    public final void y(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 2 && i == 9) {
            yi4 yi4Var = this.e;
            ((mi4) zf9Var.a).e(an.cloneSpans(yi4Var.x, -1, yi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(zf9 zf9Var) {
        if (zf9Var.f == 2) {
            yv3 yv3Var = (yv3) zf9Var.a;
            yv3Var.b.m(true);
            yv3Var.b.l();
        }
    }
}
