package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class qcc extends t84 {
    public final byte X;
    public final Object Y;

    public qcc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final kpa B1(int i) {
        switch (this.X) {
            case 2:
                kpa kpaVar = (kpa) this.Y;
                kpaVar.b = 100.0f;
                kpaVar.a = 100.0f;
                return kpaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(vi2 vi2Var, ua9 ua9Var, View view, v4 v4Var) {
        p15 p15Var;
        switch (this.X) {
            case 2:
                super.S(vi2Var, ua9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    p15Var = new p15(collectionItemInfo);
                } else {
                    p15Var = null;
                }
                if (p15Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) p15Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(vi2Var, ua9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(ua9 ua9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((scc) obj).i3) {
                    return hm.q.y;
                }
                return super.V0(ua9Var);
            case 1:
                if (((scc) obj).i3) {
                    return hm.q.y;
                }
                return super.V0(ua9Var);
            default:
                return super.V0(ua9Var);
        }
    }

    @Override
    public final void y0(ua9 ua9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(ua9Var, iArr);
                iArr[1] = Math.max(iArr[1], ema.a(1) << 1);
                return;
            default:
                super.y0(ua9Var, iArr);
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

    public qcc(scc sccVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = sccVar;
    }
}
