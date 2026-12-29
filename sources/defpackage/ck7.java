package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
public final class ck7 {
    public boolean b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int a = 0;
    public final int[] g = new int[6];
    public final int[] h = new int[6];

    public static ck7 a(TLRPC.EmojiStatus emojiStatus) {
        if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return null;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
        ck7 ck7Var = new ck7();
        ck7Var.c = -1;
        ck7Var.d = true;
        int i = tL_emojiStatusCollectible.edge_color | (-16777216);
        int[] iArr = ck7Var.g;
        iArr[0] = i;
        int i2 = tL_emojiStatusCollectible.center_color | (-16777216);
        iArr[1] = i2;
        iArr[2] = i;
        iArr[3] = i2;
        int i3 = tL_emojiStatusCollectible.text_color | (-16777216);
        iArr[4] = i3;
        iArr[5] = i3;
        System.arraycopy(iArr, 0, ck7Var.h, 0, 6);
        ck7Var.a = tL_emojiStatusCollectible.pattern_color | (-16777216);
        return ck7Var;
    }

    public static ck7 b(wbd wbdVar) {
        if (wbdVar == null) {
            return null;
        }
        ck7 ck7Var = new ck7();
        ck7Var.c = wbdVar.color_id;
        ck7Var.d = wbdVar.hidden;
        int i = wbdVar.flags;
        if ((i & 8) != 0) {
            ck7Var.e = wbdVar.channel_min_level;
        }
        if ((i & 16) != 0) {
            ck7Var.f = wbdVar.group_min_level;
        }
        System.arraycopy(p(wbdVar.colors), 0, ck7Var.g, 0, 6);
        System.arraycopy(p(wbdVar.dark_colors), 0, ck7Var.h, 0, 6);
        return ck7Var;
    }

    public static int[] p(xbd xbdVar) {
        ArrayList<Integer> arrayList;
        int[] iArr = new int[6];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        if (xbdVar instanceof zbd) {
            arrayList = ((zbd) xbdVar).colors;
        } else if (xbdVar instanceof ybd) {
            ybd ybdVar = (ybd) xbdVar;
            ArrayList<Integer> arrayList2 = ybdVar.palette_colors;
            ArrayList<Integer> arrayList3 = ybdVar.bg_colors;
            ArrayList<Integer> arrayList4 = ybdVar.story_colors;
            ArrayList<Integer> arrayList5 = new ArrayList<>();
            if (arrayList2 != null) {
                for (int i = 0; i < Math.min(2, arrayList2.size()); i++) {
                    arrayList5.add(arrayList2.get(i));
                }
            }
            if (arrayList3 != null) {
                for (int i2 = 0; i2 < Math.min(2, arrayList3.size()); i2++) {
                    arrayList5.add(arrayList3.get(i2));
                }
            }
            if (arrayList4 != null) {
                for (int i3 = 0; i3 < Math.min(2, arrayList4.size()); i3++) {
                    arrayList5.add(arrayList4.get(i3));
                }
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                Arrays.fill(iArr, arrayList.get(0).intValue() | (-16777216));
            }
            for (int i4 = 0; i4 < Math.min(6, arrayList.size()); i4++) {
                iArr[i4] = arrayList.get(i4).intValue() | (-16777216);
            }
        }
        return iArr;
    }

    public final int c(boolean z) {
        if (o(z)) {
            return j(z);
        }
        return h(z);
    }

    public final int d(boolean z) {
        int[] iArr;
        if (o(z)) {
            if (z) {
                iArr = this.h;
            } else {
                iArr = this.g;
            }
            return iArr[3];
        }
        return h(z);
    }

    public final int e(int i, ule uleVar) {
        boolean o;
        int[] iArr;
        int i2;
        if (i >= 0 && i <= 5) {
            if (this.b && (i2 = this.c) >= 0 && i2 < 7) {
                return yle.u0(yle.l8[i2], uleVar);
            }
            if (uleVar != null) {
                o = uleVar.a();
            } else {
                o = yle.I.o();
            }
            if (o) {
                iArr = this.h;
            } else {
                iArr = this.g;
            }
            return iArr[i];
        }
        return 0;
    }

    public final int f() {
        int[] iArr;
        if (yle.I.o()) {
            iArr = this.h;
        } else {
            iArr = this.g;
        }
        return iArr[0];
    }

    public final int g() {
        int[] iArr;
        if (yle.I.o()) {
            iArr = this.h;
        } else {
            iArr = this.g;
        }
        return iArr[1];
    }

    public final int h(boolean z) {
        int[] iArr;
        if (z) {
            iArr = this.h;
        } else {
            iArr = this.g;
        }
        return iArr[1];
    }

    public final int i() {
        int[] iArr;
        if (yle.I.o()) {
            iArr = this.h;
        } else {
            iArr = this.g;
        }
        return iArr[2];
    }

    public final int j(boolean z) {
        int[] iArr;
        if (z) {
            iArr = this.h;
        } else {
            iArr = this.g;
        }
        return iArr[2];
    }

    public final int k() {
        int[] iArr;
        if (yle.I.o()) {
            iArr = this.h;
        } else {
            iArr = this.g;
        }
        return iArr[4];
    }

    public final int l(boolean z) {
        if (z) {
            return this.f;
        }
        return this.e;
    }

    public final int m(boolean z) {
        int[] iArr;
        if (o(z)) {
            if (z) {
                iArr = this.h;
            } else {
                iArr = this.g;
            }
            return iArr[4];
        }
        return j(z);
    }

    public final int n(boolean z) {
        boolean o = o(z);
        int[] iArr = this.g;
        int[] iArr2 = this.h;
        if (o) {
            if (z) {
                iArr = iArr2;
            }
            return iArr[5];
        }
        if (z) {
            iArr = iArr2;
        }
        return iArr[3];
    }

    public final boolean o(boolean z) {
        int[] iArr;
        int[] iArr2 = this.g;
        int[] iArr3 = this.h;
        if (z) {
            iArr = iArr3;
        } else {
            iArr = iArr2;
        }
        int i = iArr[5];
        if (z) {
            iArr2 = iArr3;
        }
        if (i == iArr2[0]) {
            return false;
        }
        return true;
    }
}
