package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ngf extends h94 {
    public final byte X;
    public final Object Y;

    public ngf() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final xpa B1(int i) {
        switch (this.X) {
            case 2:
                xpa xpaVar = (xpa) this.Y;
                xpaVar.b = 100.0f;
                xpaVar.a = 100.0f;
                return xpaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(xh2 xh2Var, oc9 oc9Var, View view, x4 x4Var) {
        jt2 jt2Var;
        switch (this.X) {
            case 2:
                super.S(xh2Var, oc9Var, view, x4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    jt2Var = new jt2(collectionItemInfo, (byte) 2);
                } else {
                    jt2Var = null;
                }
                if (jt2Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) jt2Var.b;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(xh2Var, oc9Var, view, x4Var);
                return;
        }
    }

    @Override
    public final int V0(oc9 oc9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((pgf) obj).l3) {
                    return pm.q.y;
                }
                return super.V0(oc9Var);
            case 1:
                if (((pgf) obj).l3) {
                    return pm.q.y;
                }
                return super.V0(oc9Var);
            default:
                return super.V0(oc9Var);
        }
    }

    @Override
    public final void y0(oc9 oc9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(oc9Var, iArr);
                iArr[1] = Math.max(iArr[1], xla.a(1) << 1);
                return;
            default:
                super.y0(oc9Var, iArr);
                return;
        }
    }

    @Override
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    public ngf(pgf pgfVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = pgfVar;
    }
}
