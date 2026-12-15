package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class hz5 extends dg9 {
    public final mz5 c;

    public hz5(mz5 mz5Var) {
        this.c = mz5Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int b = fh9Var.b();
        mz5 mz5Var = this.c;
        if (b == mz5Var.n1) {
            if (mz5Var.h1.admin_id != glc.h(mz5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < mz5Var.s1 || b >= mz5Var.t1) {
            if (b >= mz5Var.E1 && b < mz5Var.F1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.I1;
    }

    @Override
    public final int d(int i) {
        mz5 mz5Var = this.c;
        if (i != mz5Var.m1 && i != mz5Var.D1 && i != mz5Var.r1 && i != mz5Var.k1) {
            if (i != mz5Var.n1) {
                if (i < mz5Var.E1 || i >= mz5Var.F1) {
                    if (i < mz5Var.s1 || i >= mz5Var.t1) {
                        if (i != mz5Var.o1 && i != mz5Var.p1) {
                            if (i == mz5Var.x1) {
                                return 3;
                            }
                            if (i == mz5Var.y1) {
                                return 4;
                            }
                            if (i == mz5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != mz5Var.A1 && i != mz5Var.B1) {
                                if (i == mz5Var.q1) {
                                    return 7;
                                }
                                if (i == mz5Var.C1) {
                                    return 8;
                                }
                                if (i == mz5Var.l1) {
                                    return 9;
                                }
                                return 0;
                            }
                            return 6;
                        }
                        return 2;
                    }
                    return 1;
                }
                return 1;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.fh9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz5.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ro4 ro4Var;
        dz5 dz5Var;
        Context context = viewGroup.getContext();
        mz5 mz5Var = this.c;
        switch (i) {
            case 1:
                dz5Var = new kz5(context);
                break;
            case 2:
                int i2 = eyb.U6;
                View amaVar = new ama(context, eyb.v0(null, i2, false), 0);
                gzb.h(i2, null, amaVar);
                dz5Var = amaVar;
                break;
            case 3:
                dz5 dz5Var2 = new dz5(this, context, mz5Var.K1, mz5Var, mz5Var.X1);
                dz5Var2.setDelegate(new gz5(this));
                dz5Var2.setLayoutParams(new rg9(-1, -2));
                dz5Var = dz5Var2;
                break;
            case 4:
                dz5Var = new lz5(mz5Var, context);
                break;
            case 5:
                ro4 ro4Var2 = new ro4(context, null);
                ro4Var2.setIsSingleCell(true);
                ro4Var2.setViewType(10);
                ro4Var2.x = false;
                ro4Var2.setPaddingLeft(bm.M(10.0f));
                ro4Var = ro4Var2;
                dz5Var = ro4Var;
                break;
            case 6:
                ro4Var = new n82(context, (byte) 10);
                dz5Var = ro4Var;
                break;
            case 7:
                dz5Var = new ama(context, (qs9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                gzb.X(textView, eyb.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, j3f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                dz5Var = frameLayout;
                break;
            case 9:
                dz5Var = new jz5(mz5Var, context);
                break;
            default:
                dz5Var = new vb5(context, mz5Var.H0);
                break;
        }
        return e37.h(dz5Var, dz5Var, -1, -2);
    }
}
