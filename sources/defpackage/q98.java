package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class q98 implements d22 {
    public final ua8 a;

    public q98(ua8 ua8Var) {
        this.a = ua8Var;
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
        ua8 ua8Var = this.a;
        TL_stories.StoryItem storyItem = ua8Var.E1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = ua8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = ua8Var.r1;
            zp3 zp3Var = kca.J;
            new Thread(new gaa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ua8Var.a0(z3);
        }
    }

    @Override
    public final void p(p1 p1Var) {
        kr7.f(this.a.s2).d(p1Var);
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
        ua8 ua8Var = this.a;
        if (ua8Var.z0.n0 && (storyItem = ua8Var.E1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || ua8Var.y2.p1.getSelectedPhotos().isEmpty())) {
                r41 r41Var = ua8Var.y2;
                if (r41Var != null) {
                    r41Var.Y(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                ua8Var.y2.W(true);
            }
            HashMap<Object, Object> selectedPhotos = ua8Var.y2.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = ua8Var.y2.p1.getSelectedPhotosOrder();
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
                            obj.t = kca.h(rr6Var.a);
                            obj.u = rr6Var.M;
                            arrayList.add(obj);
                            rr6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((jca) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = ua8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = ua8Var.r1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    kca.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, ua8Var.R1.getSendMonoForumPeerId(), ua8Var.R1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                ua8Var.R1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                ua8Var.a0(z5);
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
