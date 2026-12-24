package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class tf8 implements o22 {
    public final vg8 a;

    public tf8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        vg8 vg8Var = this.a;
        if (vg8Var.k0.n0 && (storyItem = vg8Var.p1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || vg8Var.j2.p1.getSelectedPhotos().isEmpty())) {
                l51 l51Var = vg8Var.j2;
                if (l51Var != null) {
                    l51Var.X(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                vg8Var.j2.V(true);
            }
            HashMap<Object, Object> selectedPhotos = vg8Var.j2.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = vg8Var.j2.p1.getSelectedPhotosOrder();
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
                            xv6 xv6Var = (xv6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = xv6Var.b;
                            if (!z8 && (str2 = xv6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = xv6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = xv6Var.c;
                            obj.f = xv6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = xv6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = xv6Var.n;
                            obj.j = xv6Var.r;
                            obj.h = xv6Var.x;
                            obj.k = xv6Var.s;
                            obj.r = xv6Var.L;
                            obj.t = pia.h(xv6Var.a);
                            obj.u = xv6Var.M;
                            arrayList.add(obj);
                            xv6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((oia) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = vg8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = vg8Var.c1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    pia.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, vg8Var.C1.getSendMonoForumPeerId(), vg8Var.C1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                vg8Var.C1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                vg8Var.U(z5);
            }
        }
    }

    @Override
    public final boolean I() {
        return this.a.A0();
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void T() {
        this.a.C1.V();
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        vg8 vg8Var = this.a;
        TL_stories.StoryItem storyItem = vg8Var.p1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = vg8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = vg8Var.c1;
            wr3 wr3Var = pia.J;
            new Thread(new lga(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            vg8Var.U(z3);
        }
    }

    @Override
    public final void s(p1 p1Var) {
        xw7.f(this.a.d2).d(p1Var);
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }
}
