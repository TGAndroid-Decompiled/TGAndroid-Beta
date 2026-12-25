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
public final class bo4 extends oa {
    public final Context d;
    public final eo4 e;

    public bo4(eo4 eo4Var, Context context) {
        this.e = eo4Var;
        this.d = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        wn4 wn4Var = (wn4) this.e.T.get(i);
        if (wn4Var == null) {
            return 3;
        }
        return wn4Var.a;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        eo4 eo4Var = this.e;
        ArrayList arrayList = eo4Var.T;
        wn4 wn4Var = (wn4) arrayList.get(i);
        if (wn4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((wn4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = vo9Var.f;
            View view = vo9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((m4c) view).setText(wn4Var.d);
                                return;
                            case 7:
                                ((yn4) view).e(wn4Var.m, z);
                                return;
                            case 8:
                                nn4 nn4Var = (nn4) view;
                                if (nn4Var.c != z) {
                                    nn4Var.c = z;
                                    nn4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                un4 un4Var = (un4) view;
                                eo4Var.M = un4Var;
                                un4Var.e(co.cloneSpans(eo4Var.x, -1, un4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                un4 un4Var2 = eo4Var.M;
                                if (eo4Var.getUserConfig().p()) {
                                    i7 = eo4Var.I;
                                }
                                un4Var2.d(i7, false);
                                eo4Var.M.setText(uo6.M0(2131750540, null));
                                return;
                            case 10:
                                yj8 yj8Var = (yj8) view;
                                yj8Var.setCloseAsLock(!eo4Var.getUserConfig().p());
                                if (eo4Var.getUserConfig().p()) {
                                    i7 = eo4Var.I;
                                }
                                yj8Var.a(i7, false);
                                yj8Var.setOnColorClick(new uw1(this, yj8Var, (byte) 24));
                                return;
                            case 11:
                                vn4 vn4Var = (vn4) view;
                                eo4Var.N = vn4Var;
                                vn4Var.setText(wn4Var.d);
                                nk nkVar = vn4Var.r;
                                nkVar.setText(wn4Var.e);
                                nkVar.setOnClickListener(wn4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    ln4 ln4Var = (ln4) view;
                    boolean z3 = wn4Var.l;
                    ImageView imageView = ln4Var.a;
                    TextView textView = ln4Var.b;
                    if (z3) {
                        i2 = d7c.k7;
                    } else {
                        i2 = d7c.i6;
                    }
                    f8c.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = d7c.j7;
                    } else {
                        i3 = d7c.k6;
                    }
                    f8c.X(textView, i3, null);
                    int i8 = wn4Var.k;
                    String str = wn4Var.d;
                    ImageView imageView2 = ln4Var.a;
                    if (!uo6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (uo6.a0) {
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
                    Boolean bool = ln4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        ln4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (ln4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = cn.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(k93.h).start();
                        } else {
                            if (z2) {
                                f2 = cn.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    ln4Var.d = z;
                    ln4Var.setWillNotDraw(!z);
                    ln4Var.c = i8;
                    return;
                }
                vuc vucVar = (vuc) view;
                String str2 = wn4Var.i;
                if (str2 != null) {
                    vucVar.d(str2, wn4Var.d, null, z);
                    return;
                }
                long j = wn4Var.h;
                if (j > 0) {
                    TLRPC.User b2 = eo4Var.getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        if (b2.bot) {
                            M02 = uo6.M0(2131753111, null);
                        } else if (b2.contact) {
                            M02 = uo6.M0(2131750715, null);
                        } else {
                            M02 = uo6.M0(2131750642, null);
                        }
                        vucVar.d(b2, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat O0 = eo4Var.getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    if (fh2.Y(O0)) {
                        M0 = uo6.M0(2131751913, null);
                    } else if (O0.participants_count != 0) {
                        boolean V = fh2.V(O0);
                        int i9 = O0.participants_count;
                        if (V) {
                            M0 = uo6.H(',', "Subscribers", i9);
                        } else {
                            M0 = uo6.H(',', "Members", i9);
                        }
                    } else if (!fh2.t0(O0)) {
                        if (fh2.T(O0) && !O0.megagroup) {
                            M0 = uo6.M0(2131752258, null);
                        } else {
                            M0 = uo6.M0(2131748280, null);
                        }
                    } else if (fh2.T(O0) && !O0.megagroup) {
                        M0 = uo6.M0(2131752247, null);
                    } else {
                        M0 = uo6.M0(2131748277, null);
                    }
                    vucVar.d(O0, null, M0, z);
                    return;
                }
                return;
            }
            tr5 tr5Var = (tr5) view;
            boolean z4 = wn4Var.f;
            String str3 = wn4Var.d;
            if (z4) {
                tr5Var.setText(eo4.M0(0, str3, false));
            } else {
                tr5Var.setText(str3);
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        int i2;
        vuc vucVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        z6c z6cVar2;
        z6c z6cVar3;
        Context context = this.d;
        eo4 eo4Var = this.e;
        switch (i) {
            case 0:
                view = new tr5(context, 22);
                vucVar = view;
                break;
            case 1:
                vuc vucVar2 = new vuc(context, 6, 0, false);
                vucVar2.setSelfAsSavedMessages(true);
                vucVar = vucVar2;
                break;
            case 2:
                String M0 = uo6.M0(2131750655, null);
                z6cVar = ((e) eo4Var).resourceProvider;
                ?? i04Var = new i04(this.d, (j5b) eo4Var.fragmentView, M0, false, 12, z6cVar);
                eo4Var.O = i04Var;
                i04Var.r = false;
                i04Var.s = true;
                f04 f04Var = i04Var.b;
                f04Var.getEditText().setEmojiColor(Integer.valueOf(eo4Var.getThemedColor(d7c.xi)));
                f04Var.setEmojiViewCacheType(25);
                f04Var.setText(eo4Var.x);
                i2 = ((e) eo4Var).currentAccount;
                rn.r(i2, eo4Var.y);
                r04 editText = f04Var.getEditText();
                editText.addTextChangedListener(new bk());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(cn.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                f04Var.getEditText().setImeOptions(268435462);
                vucVar = i04Var;
                break;
            case 3:
                vucVar = new qua(context, (hd9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (uo6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, eff.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (uo6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (uo6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = uo6.a0;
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
                frameLayout.addView(textView, eff.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                vucVar = frameLayout;
                break;
            case 5:
                me meVar = new me(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                meVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                meVar.addView((View) imageView2, eff.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vk3(meVar, (byte) 15));
                view = meVar;
                vucVar = view;
                break;
            case 6:
            default:
                vucVar = new m4c(context);
                break;
            case 7:
                i5 = ((e) eo4Var).currentAccount;
                vucVar = new ao4(this, this.d, eo4Var, i5, eo4Var.r.a);
                break;
            case 8:
                vucVar = new nn4(context);
                break;
            case 9:
                vucVar = new un4(eo4Var, context);
                break;
            case 10:
                Activity parentActivity = eo4Var.getParentActivity();
                i6 = ((e) eo4Var).currentAccount;
                z6cVar2 = ((e) eo4Var).resourceProvider;
                vucVar = new yj8(2, i6, z6cVar2, parentActivity);
                break;
            case 11:
                z6cVar3 = ((e) eo4Var).resourceProvider;
                vucVar = new vn4(context, z6cVar3);
                break;
        }
        return new vo9(vucVar);
    }

    @Override
    public final void y(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 2 && i == 9) {
            eo4 eo4Var = this.e;
            ((un4) vo9Var.a).e(co.cloneSpans(eo4Var.x, -1, eo4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(vo9 vo9Var) {
        if (vo9Var.f == 2) {
            i04 i04Var = (i04) vo9Var.a;
            i04Var.b.m(true);
            i04Var.b.l();
        }
    }
}
