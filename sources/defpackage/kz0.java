package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
public final class kz0 implements Comparator {
    public final byte a;
    public final Object b;

    public kz0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a;
        int a2;
        int i;
        ?? r11;
        ?? r0;
        int i2;
        byte b = this.a;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((yz0) obj3).H;
                return Integer.compare(((vz0) arrayList.get(((Integer) obj).intValue())).b, ((vz0) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                vz1 vz1Var = (vz1) obj3;
                return Integer.compare(vz1Var.d((t57) obj), vz1Var.d((t57) obj2));
            case 2:
                ArrayList arrayList2 = ((k04) obj3).H0.e1;
                int indexOf = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf2 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return 0;
                }
                return indexOf - indexOf2;
            case 3:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((t94) obj).e, Integer.MAX_VALUE) - sparseIntArray.get(((t94) obj2).e, Integer.MAX_VALUE);
            case 4:
                ao6 ao6Var = (ao6) obj3;
                a = ao6Var.a(obj2);
                a2 = ao6Var.a(obj);
                break;
            case 5:
                int[] iArr = (int[]) obj3;
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (iArr[num.intValue()] < 0) {
                    i = Integer.MAX_VALUE;
                } else {
                    i = iArr[num.intValue()];
                }
                if (iArr[num2.intValue()] >= 0) {
                    i3 = iArr[num2.intValue()];
                }
                if (i != i3) {
                    return Integer.compare(i, i3);
                }
                return Integer.compare(num.intValue(), num2.intValue());
            case 6:
                float[] fArr = ((dwa) obj3).r;
                return Float.compare(fArr[((Integer) obj).intValue()], fArr[((Integer) obj2).intValue()]);
            case 7:
                StickersActivity stickersActivity = (StickersActivity) obj3;
                int indexOf3 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 8:
                s8b s8bVar = (s8b) obj3;
                int i5 = s8bVar.a;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) obj;
                TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) obj2;
                long n = fg3.n(peerStories.peer);
                long n2 = fg3.n(peerStories2.peer);
                boolean L = s8bVar.L(n);
                boolean L2 = s8bVar.L(n2);
                boolean K = s8bVar.K(n);
                boolean K2 = s8bVar.K(n2);
                boolean G = s8bVar.G(n);
                boolean G2 = s8bVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                } else if (L == L2) {
                    if (K == K2) {
                        boolean C = cec.C(n);
                        boolean C2 = cec.C(n2);
                        if (C == C2) {
                            TLRPC.User X1 = ce7.s1(i5).X1(Long.valueOf(n));
                            if (X1 == null) {
                                r11 = 0;
                            } else {
                                r11 = X1.premium;
                            }
                            TLRPC.User X12 = ce7.s1(i5).X1(Long.valueOf(n2));
                            if (X12 == null) {
                                r0 = 0;
                            } else {
                                r0 = X12.premium;
                            }
                            if (r11 == r0) {
                                if (peerStories.stories.isEmpty()) {
                                    i2 = 0;
                                } else {
                                    i2 = ((TL_stories.StoryItem) b00.g(1, peerStories.stories)).date;
                                }
                                if (!peerStories2.stories.isEmpty()) {
                                    i4 = ((TL_stories.StoryItem) b00.g(1, peerStories2.stories)).date;
                                }
                                return i4 - i2;
                            }
                            return r0 - r11;
                        }
                        return (C2 ? 1 : 0) - (C ? 1 : 0);
                    }
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                } else {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
            case 9:
                plb plbVar = (plb) obj3;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) obj;
                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj2;
                int b2 = plbVar.b(pagetablecell);
                int b3 = plbVar.b(pagetablecell2);
                if (b2 != b3) {
                    return Integer.compare(b2, b3);
                }
                return Integer.compare(plbVar.a(pagetablecell), plbVar.a(pagetablecell2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((vob) obj2);
                a2 = spannableStringBuilder.getSpanStart((vob) obj);
                break;
        }
        return a - a2;
    }
}
