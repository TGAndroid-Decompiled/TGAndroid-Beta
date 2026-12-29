package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class f42 extends bh9 {
    public final byte c = 0;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public int f;
    public final Object h;
    public Runnable n;
    public final Object r;

    public f42(l06 l06Var) {
        this.r = l06Var;
        q5a q5aVar = new q5a(false);
        this.h = q5aVar;
        q5aVar.a = new t15(this, (byte) 19);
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
                if (ci9Var.f != 1) {
                    return false;
                }
                return true;
        }
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 >= 0 && i2 < this.d.size()) {
            return this.d.get(i2);
        }
        return null;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return this.d.size() + 2;
            default:
                int size = this.d.size();
                q5a q5aVar = (q5a) this.h;
                int size2 = q5aVar.d.size();
                int size3 = q5aVar.e.size();
                int i = size + size2;
                if (size3 != 0) {
                    i += size3 + 1;
                }
                int i2 = i + 2;
                this.f = i2;
                return i2;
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
                if (i == 0) {
                    return 2;
                }
                if (i == this.f - 1) {
                    return 4;
                }
                if (i - 1 == ((q5a) this.h).d.size() + this.d.size()) {
                    return 0;
                }
                return 1;
        }
    }

    @Override
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((j42) this.r).g0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(defpackage.ci9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f42.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View i42Var;
        View view;
        int i2;
        switch (this.c) {
            case 0:
                Context context = (Context) this.h;
                if (i != 0) {
                    if (i != 1) {
                        i42Var = new View(context);
                        i42Var.setTag(-33024);
                    } else {
                        i42Var = new View(context);
                        i42Var.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                        i42Var.setTag(-33024);
                    }
                } else {
                    i42Var = new i42(context, ((j42) this.r).c);
                }
                return new ci9(i42Var);
            default:
                Context context2 = viewGroup.getContext();
                if (i != 1) {
                    if (i != 2) {
                        if (i != 4) {
                            ?? frameLayout = new FrameLayout(context2);
                            ane.h(yle.Y6, null, frameLayout);
                            Drawable drawable = frameLayout.getResources().getDrawable(2131232755);
                            frameLayout.a = drawable;
                            ane.x(frameLayout, drawable, yle.Ii, null, PorterDuff.Mode.MULTIPLY);
                            TextView textView = new TextView(frameLayout.getContext());
                            frameLayout.b = textView;
                            eu2.t(textView, 1, 14.0f);
                            ane.X(textView, yle.Ji, null);
                            int i3 = 3;
                            if (fj6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 16);
                            if (fj6.a0) {
                                i3 = 5;
                            }
                            frameLayout.addView(textView, euh.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                            view = frameLayout;
                        } else {
                            view = new View(context2);
                        }
                    } else {
                        view = new ub((byte) 19, context2, this);
                    }
                } else {
                    view = new sj5(context2, 1, 0, false);
                }
                return new ci9(view);
        }
    }

    public f42(j42 j42Var, Context context) {
        this.r = j42Var;
        this.h = context;
    }
}
