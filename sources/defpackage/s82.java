package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
public final class s82 extends bh9 {
    public final byte c;
    public final Context d;
    public Object e;
    public Object f;
    public final Object h;

    public s82(u82 u82Var, Context context) {
        this.c = (byte) 0;
        this.h = u82Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                if (ci9Var.f != 0) {
                    return false;
                }
                return true;
            default:
                int i = ci9Var.f;
                if (i != 1 && i != 3) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return ((ArrayList) this.e).size() + 2;
            default:
                return ((iy3) this.h).w;
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 1;
                }
                if (i != b() - 1) {
                    return 0;
                }
                return 2;
            default:
                iy3 iy3Var = (iy3) this.h;
                if (i == 0) {
                    return 2;
                }
                if (i == iy3Var.h) {
                    return 1;
                }
                if (i == iy3Var.s) {
                    return 0;
                }
                return 3;
        }
    }

    @Override
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((u82) this.h).e0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        byte b = this.c;
        Object obj = null;
        boolean z = true;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                if (ci9Var.f == 0) {
                    eb9 eb9Var = (eb9) ci9Var.a;
                    if (i == b() - 2) {
                        z = false;
                    }
                    ArrayList arrayList = (ArrayList) this.e;
                    int i2 = i - 1;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        obj = arrayList.get(i2);
                    }
                    if (obj instanceof ib9) {
                        ib9 ib9Var = (ib9) obj;
                        eb9Var.a(ib9Var, (String) this.f, z);
                        eb9Var.d.a(((u82) obj2).Q.contains(Integer.valueOf(ib9Var.a)), false);
                        return;
                    }
                    return;
                }
                return;
            default:
                iy3 iy3Var = (iy3) obj2;
                int i3 = ci9Var.f;
                View view = ci9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 3) {
                            sj5 sj5Var = (sj5) view;
                            Long l = (Long) iy3Var.e.get(i - iy3Var.n);
                            long longValue = l.longValue();
                            if (gj3.D(longValue)) {
                                k2d b2 = iy3Var.getMessagesController().b2(l);
                                if (i == iy3Var.r - 1) {
                                    z = false;
                                }
                                sj5Var.e(b2, null, null, z);
                                return;
                            }
                            bxb O0 = iy3Var.getMessagesController().O0(Long.valueOf(-longValue));
                            if (i == iy3Var.r - 1) {
                                z = false;
                            }
                            sj5Var.e(O0, null, null, z);
                            return;
                        }
                        return;
                    }
                    pie pieVar = (pie) view;
                    pieVar.g(-1, yle.k6);
                    if (((Drawable) this.e) == null) {
                        Context context = this.d;
                        this.e = context.getResources().getDrawable(2131232590);
                        this.f = context.getResources().getDrawable(2131232591);
                    }
                    Drawable drawable = (Drawable) this.e;
                    Drawable drawable2 = (Drawable) this.f;
                    int i4 = yle.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    ane.x(pieVar, drawable, i4, null, mode);
                    ane.x(pieVar, drawable2, yle.e7, null, mode);
                    wo2 wo2Var = new wo2(drawable, drawable2);
                    String M0 = fj6.M0(2131745191, null);
                    if (iy3Var.n == -1) {
                        z = false;
                    }
                    pieVar.p(M0, wo2Var, z);
                    pieVar.getImageView().setPadding(0, nm.M(7.0f), 0, 0);
                    return;
                }
                fje fjeVar = (fje) view;
                if (i == iy3Var.s) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    int i5 = iy3Var.x;
                    if (i5 == 0) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131751135, null));
                    } else if (i5 == 1) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131751134, null));
                    }
                    if (apa.q.length() > 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) nm.X2(fj6.M0(2131742182, null)));
                    }
                    fjeVar.setText(spannableStringBuilder);
                    return;
                }
                return;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View eb9Var;
        hy3 hy3Var;
        int i2;
        byte b = this.c;
        Context context = this.d;
        Object obj = this.h;
        switch (b) {
            case 0:
                if (i != 0) {
                    if (i != 1) {
                        eb9Var = new View(context);
                        eb9Var.setTag(-33024);
                    } else {
                        eb9Var = new View(context);
                        eb9Var.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                        eb9Var.setTag(-33024);
                    }
                } else {
                    eb9Var = new eb9(((u82) obj).c, context, false);
                }
                return new ci9(eb9Var);
            default:
                iy3 iy3Var = (iy3) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            FrameLayout sj5Var = new sj5(context, 0, 0, false);
                            ImageView l = sh4.l(context, 2131231637);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            sj5Var.setTag(2131296587, l);
                            if (fj6.a0) {
                                i2 = 3;
                            } else {
                                i2 = 5;
                            }
                            sj5Var.addView(l, euh.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                            l.setOnTouchListener(new f8(this, sj5Var, (byte) 2));
                            ane.s(l, yle.V8, null, PorterDuff.Mode.MULTIPLY);
                            hy3Var = sj5Var;
                        } else {
                            hy3 hy3Var2 = new hy3(iy3Var, context);
                            iy3Var.f = hy3Var2;
                            hy3Var = hy3Var2;
                        }
                    } else {
                        FrameLayout pieVar = new pie(context);
                        ane.h(yle.X5, null, pieVar);
                        hy3Var = pieVar;
                    }
                } else {
                    FrameLayout fjeVar = new fje(context);
                    ane.Z(fjeVar, context, 2131231239, yle.V6);
                    hy3Var = fjeVar;
                }
                return new ci9(hy3Var);
        }
    }

    @Override
    public final void y(ci9 ci9Var) {
        switch (this.c) {
            case 1:
                int i = ci9Var.f;
                if (i == 3 || i == 1) {
                    ane.h(yle.X5, null, ci9Var.a);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public s82(iy3 iy3Var, Context context) {
        this.c = (byte) 1;
        this.h = iy3Var;
        this.d = context;
    }
}
