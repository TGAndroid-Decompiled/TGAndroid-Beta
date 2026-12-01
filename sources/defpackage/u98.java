package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class u98 implements d22 {
    public final ya8 a;

    public u98(ya8 ya8Var) {
        this.a = ya8Var;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void b0() {
        this.a.R1.V();
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        ya8 ya8Var = this.a;
        TL_stories.StoryItem storyItem = ya8Var.E1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = ya8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = ya8Var.r1;
            zp3 zp3Var = oca.J;
            new Thread(new kaa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ya8Var.a0(z3);
        }
    }

    @Override
    public final void p(p1 p1Var) {
        or7.f(this.a.s2).d(p1Var);
    }

    @Override
    public final boolean x() {
        return this.a.G0();
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        ya8 ya8Var = this.a;
        if (ya8Var.z0.n0 && (storyItem = ya8Var.E1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || ya8Var.y2.p1.getSelectedPhotos().isEmpty())) {
                r41 r41Var = ya8Var.y2;
                if (r41Var != null) {
                    r41Var.Y(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                ya8Var.y2.W(true);
            }
            HashMap<Object, Object> selectedPhotos = ya8Var.y2.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = ya8Var.y2.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                int i5 = 0;
                int i6 = 0;
                while (i6 < Math.ceil(selectedPhotos.size() / 10.0f)) {
                    int i7 = i6 * 10;
                    int min = Math.min(10, selectedPhotos.size() - i7);
                    ArrayList arrayList = new ArrayList();
                    for (int i8 = i5; i8 < min; i8++) {
                        int i9 = i7 + i8;
                        if (i9 < selectedPhotosOrder.size()) {
                            rr6 rr6Var = (rr6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = rr6Var.b;
                            if (!z8 && (str2 = rr6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = rr6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = rr6Var.c;
                            obj.f = rr6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = rr6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = rr6Var.n;
                            obj.j = rr6Var.r;
                            obj.h = rr6Var.x;
                            obj.k = rr6Var.s;
                            obj.r = rr6Var.L;
                            obj.t = oca.h(rr6Var.a);
                            obj.u = rr6Var.M;
                            arrayList.add(obj);
                            rr6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((nca) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = ya8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = ya8Var.r1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    oca.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, ya8Var.R1.getSendMonoForumPeerId(), ya8Var.R1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                ya8Var.R1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                ya8Var.a0(z5);
            }
        }
    }

    @Override
    public final void L() {
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }
}
