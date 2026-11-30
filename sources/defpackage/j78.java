package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class j78 implements q12 {
    public final m88 a;

    public j78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void O0(vq0 vq0Var) {
        ep7.f(this.a.m2).d(vq0Var);
    }

    @Override
    public final void V() {
        this.a.L1.U();
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        m88 m88Var = this.a;
        TL_stories.StoryItem storyItem = m88Var.y1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = m88Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = m88Var.l1;
            dp3 dp3Var = eaa.J;
            new Thread(new z7a(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            m88Var.a0(z3);
        }
    }

    @Override
    public final boolean o() {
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
        m88 m88Var = this.a;
        if (m88Var.t0.n0 && (storyItem = m88Var.y1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || m88Var.s2.d2.getSelectedPhotos().isEmpty())) {
                g41 g41Var = m88Var.s2;
                if (g41Var != null) {
                    g41Var.I(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                m88Var.s2.a(true);
            }
            HashMap<Object, Object> selectedPhotos = m88Var.s2.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = m88Var.s2.d2.getSelectedPhotosOrder();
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
                            rp6 rp6Var = (rp6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = rp6Var.b;
                            if (!z8 && (str2 = rp6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = rp6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = rp6Var.c;
                            obj.f = rp6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = rp6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = rp6Var.n;
                            obj.j = rp6Var.r;
                            obj.h = rp6Var.x;
                            obj.k = rp6Var.s;
                            obj.r = rp6Var.L;
                            obj.t = eaa.h(rp6Var.a);
                            obj.u = rp6Var.M;
                            arrayList.add(obj);
                            rp6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((daa) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = m88Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = m88Var.l1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    eaa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, m88Var.L1.getSendMonoForumPeerId(), m88Var.L1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                m88Var.L1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                m88Var.a0(z5);
            }
        }
    }

    @Override
    public final void R() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }
}
