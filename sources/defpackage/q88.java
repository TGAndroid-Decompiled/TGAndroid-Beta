package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class q88 implements q12 {
    public final t98 a;

    public q88(t98 t98Var) {
        this.a = t98Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        t98 t98Var = this.a;
        if (t98Var.z0.n0 && (storyItem = t98Var.E1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || t98Var.y2.d2.getSelectedPhotos().isEmpty())) {
                g41 g41Var = t98Var.y2;
                if (g41Var != null) {
                    g41Var.I(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                t98Var.y2.a(true);
            }
            HashMap<Object, Object> selectedPhotos = t98Var.y2.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = t98Var.y2.d2.getSelectedPhotosOrder();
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
                            uq6 uq6Var = (uq6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = uq6Var.b;
                            if (!z8 && (str2 = uq6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = uq6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = uq6Var.c;
                            obj.f = uq6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = uq6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = uq6Var.n;
                            obj.j = uq6Var.r;
                            obj.h = uq6Var.x;
                            obj.k = uq6Var.s;
                            obj.r = uq6Var.L;
                            obj.t = kba.h(uq6Var.a);
                            obj.u = uq6Var.M;
                            arrayList.add(obj);
                            uq6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((jba) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = t98Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = t98Var.r1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    kba.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, t98Var.R1.getSendMonoForumPeerId(), t98Var.R1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                t98Var.R1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                t98Var.a0(z5);
            }
        }
    }

    @Override
    public final boolean J() {
        return this.a.G0();
    }

    @Override
    public final boolean O0() {
        return false;
    }

    @Override
    public final void b1(vq0 vq0Var) {
        lq7.f(this.a.s2).d(vq0Var);
    }

    @Override
    public final void m0() {
        this.a.R1.U();
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        t98 t98Var = this.a;
        TL_stories.StoryItem storyItem = t98Var.E1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = t98Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = t98Var.r1;
            gp3 gp3Var = kba.J;
            new Thread(new g9a(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            t98Var.a0(z3);
        }
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void v0(Object obj) {
    }
}
