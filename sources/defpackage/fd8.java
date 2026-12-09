package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class fd8 implements z22 {
    public final ie8 a;

    public fd8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override
    public final void I() {
        this.a.B1.V();
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        ie8 ie8Var = this.a;
        TL_stories.StoryItem storyItem = ie8Var.o1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = ie8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = ie8Var.b1;
            dr3 dr3Var = qfa.J;
            new Thread(new mda(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ie8Var.U(z3);
        }
    }

    @Override
    public final void l(p1 p1Var) {
        dv7.f(this.a.c2).d(p1Var);
    }

    @Override
    public final boolean w() {
        return this.a.A0();
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        ie8 ie8Var = this.a;
        if (ie8Var.j0.n0 && (storyItem = ie8Var.o1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || ie8Var.i2.p1.getSelectedPhotos().isEmpty())) {
                o51 o51Var = ie8Var.i2;
                if (o51Var != null) {
                    o51Var.Y(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                ie8Var.i2.W(true);
            }
            HashMap<Object, Object> selectedPhotos = ie8Var.i2.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = ie8Var.i2.p1.getSelectedPhotosOrder();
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
                            hu6 hu6Var = (hu6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = hu6Var.b;
                            if (!z8 && (str2 = hu6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = hu6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = hu6Var.c;
                            obj.f = hu6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = hu6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = hu6Var.n;
                            obj.j = hu6Var.r;
                            obj.h = hu6Var.x;
                            obj.k = hu6Var.s;
                            obj.r = hu6Var.L;
                            obj.t = qfa.h(hu6Var.a);
                            obj.u = hu6Var.M;
                            arrayList.add(obj);
                            hu6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((pfa) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = ie8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = ie8Var.b1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    qfa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, ie8Var.B1.getSendMonoForumPeerId(), ie8Var.B1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                ie8Var.B1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                ie8Var.U(z5);
            }
        }
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void H() {
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }
}
