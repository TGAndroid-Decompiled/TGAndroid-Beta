package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class pb2 implements Runnable {
    public final byte a;
    public final ec2 b;

    public pb2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                ec2Var.r2();
                return;
            case 1:
                ec2Var.s2();
                return;
            case 2:
                gc9 gc9Var = ec2Var.x;
                gc9Var.a(ec2Var.lc);
                gc9Var.a(ec2Var.mc);
                ec2Var.k3();
                y57 y57Var = ec2Var.Q5;
                if (y57Var != null) {
                    y57Var.n0(null);
                    y57 y57Var2 = ec2Var.Q5;
                    if (y57Var2.z != null) {
                        y57Var2.z = null;
                        y57Var2.k0();
                    }
                    yb2 yb2Var = ec2Var.fb;
                    if (yb2Var != null) {
                        yb2Var.A0(ec2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (ec2Var.e8 && !ec2Var.f8 && ec2Var.g8) {
                    ec2Var.f8 = true;
                    ec2Var.Xa.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 4:
                ec2Var.Xa.setState(new int[0]);
                ec2Var.invalidate();
                return;
            case 5:
                ec2Var.P5 = false;
                ec2Var.getMessageObject().N0 = true;
                w57 w57Var = ec2Var.q3;
                if (w57Var != null) {
                    ArrayList arrayList = w57Var.e;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((v57) obj).y.clear();
                    }
                }
                w57 w57Var2 = ec2Var.m3;
                if (w57Var2 != null) {
                    ArrayList arrayList2 = w57Var2.e;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((v57) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = ec2Var.Q5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((v57) obj3).y.clear();
                        }
                    }
                }
                ec2Var.invalidate();
                return;
            case 6:
                ec2Var.getMessageObject().C.N0 = true;
                ec2Var.gc.clear();
                ec2Var.invalidate();
                return;
            case 7:
                yb2 yb2Var2 = ec2Var.fb;
                if (yb2Var2 != null) {
                    yb2Var2.A0(ec2Var, false);
                    return;
                }
                return;
            case 8:
                ec2Var.Xa.setState(new int[0]);
                ec2Var.invalidate();
                return;
            case 9:
                ec2Var.post(new pb2(ec2Var, (byte) 5));
                return;
            case 10:
                yb2 yb2Var3 = ec2Var.fb;
                if (yb2Var3 != null) {
                    yb2Var3.a1(ec2Var);
                    return;
                }
                return;
            case 11:
                ec2Var.k3();
                return;
            case 12:
                int i3 = u39.v;
                if (ec2Var != null) {
                    ec2Var.invalidate();
                }
                if (ec2Var.getParent() instanceof View) {
                    ((View) ec2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = u39.v;
                if (ec2Var != null) {
                    ec2Var.invalidate();
                }
                if (ec2Var.getParent() instanceof View) {
                    ((View) ec2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
