package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class nsc extends zd4 {
    public final byte X;
    public final Object Y;

    public nsc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final g4b B1(int i) {
        switch (this.X) {
            case 2:
                g4b g4bVar = (g4b) this.Y;
                g4bVar.b = 100.0f;
                g4bVar.a = 100.0f;
                return g4bVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(bl2 bl2Var, zn9 zn9Var, View view, v4 v4Var) {
        ha5 ha5Var;
        switch (this.X) {
            case 2:
                super.S(bl2Var, zn9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    ha5Var = new ha5(collectionItemInfo);
                } else {
                    ha5Var = null;
                }
                if (ha5Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) ha5Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(bl2Var, zn9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(zn9 zn9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((qsc) obj).m3) {
                    return cm.q.y;
                }
                return super.V0(zn9Var);
            case 1:
                if (((qsc) obj).m3) {
                    return cm.q.y;
                }
                return super.V0(zn9Var);
            default:
                return super.V0(zn9Var);
        }
    }

    @Override
    public final void y0(zn9 zn9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(zn9Var, iArr);
                iArr[1] = Math.max(iArr[1], q0b.a(1) << 1);
                return;
            default:
                super.y0(zn9Var, iArr);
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

    public nsc(qsc qscVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = qscVar;
    }
}
