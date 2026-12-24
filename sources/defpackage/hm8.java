package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class hm8 implements u42 {
    public final jn8 a;

    public hm8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        jn8 jn8Var = this.a;
        if (jn8Var.n0.q0 && (storyItem = jn8Var.s1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || jn8Var.m2.s1.getSelectedPhotos().isEmpty())) {
                f71 f71Var = jn8Var.m2;
                if (f71Var != null) {
                    f71Var.X(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                jn8Var.m2.V(true);
            }
            HashMap<Object, Object> selectedPhotos = jn8Var.m2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = jn8Var.m2.s1.getSelectedPhotosOrder();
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
                            a27 a27Var = (a27) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = a27Var.b;
                            if (!z8 && (str2 = a27Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = a27Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = a27Var.c;
                            obj.f = a27Var.g;
                            obj.o = z8;
                            CharSequence charSequence = a27Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = a27Var.n;
                            obj.j = a27Var.r;
                            obj.h = a27Var.x;
                            obj.k = a27Var.s;
                            obj.r = a27Var.L;
                            obj.t = eqa.h(a27Var.a);
                            obj.u = a27Var.M;
                            arrayList.add(obj);
                            a27Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((dqa) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = jn8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = jn8Var.f1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    eqa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, jn8Var.F1.getSendMonoForumPeerId(), jn8Var.F1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                jn8Var.F1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                jn8Var.U(z5);
            }
        }
    }

    @Override
    public final boolean K() {
        return this.a.A0();
    }

    @Override
    public final boolean N0() {
        return false;
    }

    @Override
    public final void k0() {
        this.a.F1.W();
    }

    @Override
    public final void u(o1 o1Var) {
        j38.f(this.a.g2).d(o1Var);
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        jn8 jn8Var = this.a;
        TL_stories.StoryItem storyItem = jn8Var.s1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = jn8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = jn8Var.f1;
            pv3 pv3Var = eqa.M;
            new Thread(new boa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            jn8Var.U(z3);
        }
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void B0(TLRPC.User user) {
    }

    @Override
    public final void y0(Object obj) {
    }
}
