package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ofc extends r94 {
    public final byte X;
    public final Object Y;

    public ofc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final gsa B1(int i) {
        switch (this.X) {
            case 2:
                gsa gsaVar = (gsa) this.Y;
                gsaVar.b = 100.0f;
                gsaVar.a = 100.0f;
                return gsaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(dj2 dj2Var, md9 md9Var, View view, v4 v4Var) {
        uu2 uu2Var;
        switch (this.X) {
            case 2:
                super.S(dj2Var, md9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    uu2Var = new uu2(collectionItemInfo);
                } else {
                    uu2Var = null;
                }
                if (uu2Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) uu2Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(dj2Var, md9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(md9 md9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((qfc) obj).i3) {
                    return ol.q.y;
                }
                return super.V0(md9Var);
            case 1:
                if (((qfc) obj).i3) {
                    return ol.q.y;
                }
                return super.V0(md9Var);
            default:
                return super.V0(md9Var);
        }
    }

    @Override
    public final void y0(md9 md9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(md9Var, iArr);
                iArr[1] = Math.max(iArr[1], zoa.a(1) << 1);
                return;
            default:
                super.y0(md9Var, iArr);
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

    public ofc(qfc qfcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = qfcVar;
    }
}
