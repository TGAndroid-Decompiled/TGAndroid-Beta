package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class b32 extends qb9 {
    public final byte c = 0;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public int f;
    public final Object h;
    public Runnable n;
    public final Object r;

    public b32(zw5 zw5Var) {
        this.r = zw5Var;
        sz9 sz9Var = new sz9(false);
        this.h = sz9Var;
        sz9Var.a = new dz4(this, (byte) 19);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                if (rc9Var.f != 0) {
                    return false;
                }
                return true;
            default:
                if (rc9Var.f != 1) {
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
                sz9 sz9Var = (sz9) this.h;
                int size2 = sz9Var.d.size();
                int size3 = sz9Var.e.size();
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
                if (i - 1 == ((sz9) this.h).d.size() + this.d.size()) {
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
                ((f32) this.r).f0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(defpackage.rc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b32.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View e32Var;
        View view;
        int i2;
        switch (this.c) {
            case 0:
                Context context = (Context) this.h;
                if (i != 0) {
                    if (i != 1) {
                        e32Var = new View(context);
                        e32Var.setTag(-33024);
                    } else {
                        e32Var = new View(context);
                        e32Var.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                        e32Var.setTag(-33024);
                    }
                } else {
                    e32Var = new e32(context, ((f32) this.r).c);
                }
                return new rc9(e32Var);
            default:
                Context context2 = viewGroup.getContext();
                if (i != 1) {
                    if (i != 2) {
                        if (i != 4) {
                            ?? frameLayout = new FrameLayout(context2);
                            bwe.h(ave.Y6, null, frameLayout);
                            Drawable drawable = frameLayout.getResources().getDrawable(2131232755);
                            frameLayout.a = drawable;
                            bwe.x(frameLayout, drawable, ave.Ii, null, PorterDuff.Mode.MULTIPLY);
                            TextView textView = new TextView(frameLayout.getContext());
                            frameLayout.b = textView;
                            os2.t(textView, 1, 14.0f);
                            bwe.X(textView, ave.Ji, null);
                            int i3 = 3;
                            if (rf6.a0) {
                                i2 = 5;
                            } else {
                                i2 = 3;
                            }
                            textView.setGravity(i2 | 16);
                            if (rf6.a0) {
                                i3 = 5;
                            }
                            frameLayout.addView(textView, g2i.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                            view = frameLayout;
                        } else {
                            view = new View(context2);
                        }
                    } else {
                        view = new wb((byte) 20, context2, this);
                    }
                } else {
                    view = new tg5(context2, 1, 0, false);
                }
                return new rc9(view);
        }
    }

    public b32(f32 f32Var, Context context) {
        this.r = f32Var;
        this.h = context;
    }
}
