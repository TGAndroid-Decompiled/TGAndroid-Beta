package defpackage;

import java.util.Arrays;
public final class ga {
    public static final ga c = new ga(new ea[0]);
    public static final ea d;
    public static final String e;
    public final int a;
    public final ea[] b;

    static {
        ea eaVar = new ea(-1, new int[0], new tx6[0], new long[0], new String[0], new fa[0]);
        int[] iArr = eaVar.d;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = eaVar.e;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        tx6[] tx6VarArr = (tx6[]) Arrays.copyOf(eaVar.c, 0);
        String[] strArr = (String[]) Arrays.copyOf(eaVar.f, 0);
        fa[] faVarArr = eaVar.g;
        d = new ea(0, copyOf, tx6VarArr, copyOf2, strArr, (fa[]) Arrays.copyOf(faVarArr, Math.max(0, faVarArr.length)));
        String str = dkc.a;
        e = "1";
    }

    public ga(ea[] eaVarArr) {
        this.a = eaVarArr.length;
        this.b = eaVarArr;
    }

    public final ea a(int i) {
        if (i < 0) {
            return d;
        }
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ga.class == obj.getClass()) {
                ga gaVar = (ga) obj;
                if (this.a == gaVar.a && Arrays.equals(this.b, gaVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (((this.a * 29791) + 1) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i = 0;
        while (true) {
            ea[] eaVarArr = this.b;
            if (i < eaVarArr.length) {
                sb.append("adGroup(timeUs=0, contentResumeOffsetUs=0, ads=[");
                eaVarArr[i].getClass();
                eaVarArr[i].getClass();
                for (int i2 = 0; i2 < eaVarArr[i].d.length; i2++) {
                    sb.append("ad(state=");
                    int i3 = eaVarArr[i].d[i2];
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        sb.append('?');
                                    } else {
                                        sb.append('!');
                                    }
                                } else {
                                    sb.append('P');
                                }
                            } else {
                                sb.append('S');
                            }
                        } else {
                            sb.append('R');
                        }
                    } else {
                        sb.append('_');
                    }
                    sb.append(", durationUs=");
                    sb.append(eaVarArr[i].e[i2]);
                    sb.append(')');
                    if (i2 < eaVarArr[i].d.length - 1) {
                        sb.append(", ");
                    }
                }
                sb.append("])");
                if (i < eaVarArr.length - 1) {
                    sb.append(", ");
                }
                i++;
            } else {
                sb.append("])");
                return sb.toString();
            }
        }
    }
}
