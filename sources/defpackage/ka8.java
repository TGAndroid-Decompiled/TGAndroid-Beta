package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ka8 implements q22 {
    public final ob8 a;

    public ka8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override
    public final void b0() {
        this.a.V1.V();
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        ob8 ob8Var = this.a;
        TL_stories.StoryItem storyItem = ob8Var.I1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = ob8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = ob8Var.v1;
            uq3 uq3Var = dda.J;
            new Thread(new zaa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ob8Var.c0(z3);
        }
    }

    @Override
    public final void n(p1 p1Var) {
        es7.f(this.a.w2).d(p1Var);
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        ob8 ob8Var = this.a;
        if (ob8Var.D0.n0 && (storyItem = ob8Var.I1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || ob8Var.C2.p1.getSelectedPhotos().isEmpty())) {
                d51 d51Var = ob8Var.C2;
                if (d51Var != null) {
                    d51Var.Y(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                ob8Var.C2.W(true);
            }
            HashMap<Object, Object> selectedPhotos = ob8Var.C2.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = ob8Var.C2.p1.getSelectedPhotosOrder();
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
                            ls6 ls6Var = (ls6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = ls6Var.b;
                            if (!z8 && (str2 = ls6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = ls6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = ls6Var.c;
                            obj.f = ls6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = ls6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = ls6Var.n;
                            obj.j = ls6Var.r;
                            obj.h = ls6Var.x;
                            obj.k = ls6Var.s;
                            obj.r = ls6Var.L;
                            obj.t = dda.h(ls6Var.a);
                            obj.u = ls6Var.M;
                            arrayList.add(obj);
                            ls6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((cda) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = ob8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = ob8Var.v1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    dda.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, ob8Var.V1.getSendMonoForumPeerId(), ob8Var.V1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                ob8Var.V1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                ob8Var.c0(z5);
            }
        }
    }

    @Override
    public final boolean x() {
        return this.a.I0();
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }
}
