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
public final class r82 extends jf9 {
    public final byte c;
    public final Context d;
    public Object e;
    public Object f;
    public final Object h;

    public r82(t82 t82Var, Context context) {
        this.c = (byte) 0;
        this.h = t82Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                if (kg9Var.f != 0) {
                    return false;
                }
                return true;
            default:
                int i = kg9Var.f;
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
                return ((hy3) this.h).w;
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
                hy3 hy3Var = (hy3) this.h;
                if (i == 0) {
                    return 2;
                }
                if (i == hy3Var.h) {
                    return 1;
                }
                if (i == hy3Var.s) {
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
                ((t82) this.h).e0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        byte b = this.c;
        Object obj = null;
        boolean z = true;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                if (kg9Var.f == 0) {
                    l99 l99Var = (l99) kg9Var.a;
                    if (i == b() - 2) {
                        z = false;
                    }
                    ArrayList arrayList = (ArrayList) this.e;
                    int i2 = i - 1;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        obj = arrayList.get(i2);
                    }
                    if (obj instanceof p99) {
                        p99 p99Var = (p99) obj;
                        l99Var.a(p99Var, (String) this.f, z);
                        l99Var.d.a(((t82) obj2).Q.contains(Integer.valueOf(p99Var.a)), false);
                        return;
                    }
                    return;
                }
                return;
            default:
                hy3 hy3Var = (hy3) obj2;
                int i3 = kg9Var.f;
                View view = kg9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 3) {
                            qj5 qj5Var = (qj5) view;
                            Long l = (Long) hy3Var.e.get(i - hy3Var.n);
                            long longValue = l.longValue();
                            if (fj3.D(longValue)) {
                                qzc b2 = hy3Var.getMessagesController().b2(l);
                                if (i == hy3Var.r - 1) {
                                    z = false;
                                }
                                qj5Var.e(b2, null, null, z);
                                return;
                            }
                            tub O0 = hy3Var.getMessagesController().O0(Long.valueOf(-longValue));
                            if (i == hy3Var.r - 1) {
                                z = false;
                            }
                            qj5Var.e(O0, null, null, z);
                            return;
                        }
                        return;
                    }
                    tfe tfeVar = (tfe) view;
                    tfeVar.g(-1, aje.k6);
                    if (((Drawable) this.e) == null) {
                        Context context = this.d;
                        this.e = context.getResources().getDrawable(2131232590);
                        this.f = context.getResources().getDrawable(2131232591);
                    }
                    Drawable drawable = (Drawable) this.e;
                    Drawable drawable2 = (Drawable) this.f;
                    int i4 = aje.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    cke.x(tfeVar, drawable, i4, null, mode);
                    cke.x(tfeVar, drawable2, aje.e7, null, mode);
                    vo2 vo2Var = new vo2(drawable, drawable2);
                    String M0 = ki6.M0(2131745224, null);
                    if (hy3Var.n == -1) {
                        z = false;
                    }
                    tfeVar.p(M0, vo2Var, z);
                    tfeVar.getImageView().setPadding(0, nm.M(7.0f), 0, 0);
                    return;
                }
                jge jgeVar = (jge) view;
                if (i == hy3Var.s) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    int i5 = hy3Var.x;
                    if (i5 == 0) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131751135, null));
                    } else if (i5 == 1) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131751134, null));
                    }
                    if (fna.q.length() > 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) nm.X2(ki6.M0(2131742217, null)));
                    }
                    jgeVar.setText(spannableStringBuilder);
                    return;
                }
                return;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View l99Var;
        gy3 gy3Var;
        int i2;
        byte b = this.c;
        Context context = this.d;
        Object obj = this.h;
        switch (b) {
            case 0:
                if (i != 0) {
                    if (i != 1) {
                        l99Var = new View(context);
                        l99Var.setTag(-33024);
                    } else {
                        l99Var = new View(context);
                        l99Var.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                        l99Var.setTag(-33024);
                    }
                } else {
                    l99Var = new l99(((t82) obj).c, context, false);
                }
                return new kg9(l99Var);
            default:
                hy3 hy3Var = (hy3) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            FrameLayout qj5Var = new qj5(context, 0, 0, false);
                            ImageView l = rh4.l(context, 2131231637);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            qj5Var.setTag(2131296587, l);
                            if (ki6.a0) {
                                i2 = 3;
                            } else {
                                i2 = 5;
                            }
                            qj5Var.addView(l, nqh.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                            l.setOnTouchListener(new f8(this, qj5Var, (byte) 2));
                            cke.s(l, aje.V8, null, PorterDuff.Mode.MULTIPLY);
                            gy3Var = qj5Var;
                        } else {
                            gy3 gy3Var2 = new gy3(hy3Var, context);
                            hy3Var.f = gy3Var2;
                            gy3Var = gy3Var2;
                        }
                    } else {
                        FrameLayout tfeVar = new tfe(context);
                        cke.h(aje.X5, null, tfeVar);
                        gy3Var = tfeVar;
                    }
                } else {
                    FrameLayout jgeVar = new jge(context);
                    cke.Z(jgeVar, context, 2131231239, aje.V6);
                    gy3Var = jgeVar;
                }
                return new kg9(gy3Var);
        }
    }

    @Override
    public final void y(kg9 kg9Var) {
        switch (this.c) {
            case 1:
                int i = kg9Var.f;
                if (i == 3 || i == 1) {
                    cke.h(aje.X5, null, kg9Var.a);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public r82(hy3 hy3Var, Context context) {
        this.c = (byte) 1;
        this.h = hy3Var;
        this.d = context;
    }
}
