package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class fcc extends z74 {
    public final byte X;
    public final Object Y;

    public fcc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final cpa B1(int i) {
        switch (this.X) {
            case 2:
                cpa cpaVar = (cpa) this.Y;
                cpaVar.b = 100.0f;
                cpaVar.a = 100.0f;
                return cpaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(wh2 wh2Var, ka9 ka9Var, View view, v4 v4Var) {
        t05 t05Var;
        switch (this.X) {
            case 2:
                super.S(wh2Var, ka9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    t05Var = new t05(collectionItemInfo);
                } else {
                    t05Var = null;
                }
                if (t05Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) t05Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(wh2Var, ka9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(ka9 ka9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((hcc) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(ka9Var);
            case 1:
                if (((hcc) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(ka9Var);
            default:
                return super.V0(ka9Var);
        }
    }

    @Override
    public final void y0(ka9 ka9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(ka9Var, iArr);
                iArr[1] = Math.max(iArr[1], wla.a(1) << 1);
                return;
            default:
                super.y0(ka9Var, iArr);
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

    public fcc(hcc hccVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = hccVar;
    }
}
