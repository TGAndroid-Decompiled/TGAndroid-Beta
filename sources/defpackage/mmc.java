package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class mmc extends ma4 {
    public final byte X;
    public final Object Y;

    public mmc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final jya B1(int i) {
        switch (this.X) {
            case 2:
                jya jyaVar = (jya) this.Y;
                jyaVar.b = 100.0f;
                jyaVar.a = 100.0f;
                return jyaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(yj2 yj2Var, zi9 zi9Var, View view, v4 v4Var) {
        d65 d65Var;
        switch (this.X) {
            case 2:
                super.S(yj2Var, zi9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    d65Var = new d65(collectionItemInfo);
                } else {
                    d65Var = null;
                }
                if (d65Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) d65Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(yj2Var, zi9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(zi9 zi9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((pmc) obj).i3) {
                    return bm.q.y;
                }
                return super.V0(zi9Var);
            case 1:
                if (((pmc) obj).i3) {
                    return bm.q.y;
                }
                return super.V0(zi9Var);
            default:
                return super.V0(zi9Var);
        }
    }

    @Override
    public final void y0(zi9 zi9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(zi9Var, iArr);
                iArr[1] = Math.max(iArr[1], oua.a(1) << 1);
                return;
            default:
                super.y0(zi9Var, iArr);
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

    public mmc(pmc pmcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = pmcVar;
    }
}
