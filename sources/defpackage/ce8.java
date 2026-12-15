package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ce8 implements v22 {
    public final ff8 a;

    public ce8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override
    public final void A(p1 p1Var) {
        sv7.f(this.a.d2).d(p1Var);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        ff8 ff8Var = this.a;
        if (ff8Var.k0.n0 && (storyItem = ff8Var.p1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || ff8Var.j2.p1.getSelectedPhotos().isEmpty())) {
                o51 o51Var = ff8Var.j2;
                if (o51Var != null) {
                    o51Var.Y(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                ff8Var.j2.W(true);
            }
            HashMap<Object, Object> selectedPhotos = ff8Var.j2.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = ff8Var.j2.p1.getSelectedPhotosOrder();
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
                            uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = uu6Var.b;
                            if (!z8 && (str2 = uu6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = uu6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = uu6Var.c;
                            obj.f = uu6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = uu6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = uu6Var.n;
                            obj.j = uu6Var.r;
                            obj.h = uu6Var.x;
                            obj.k = uu6Var.s;
                            obj.r = uu6Var.L;
                            obj.t = rga.h(uu6Var.a);
                            obj.u = uu6Var.M;
                            arrayList.add(obj);
                            uu6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((qga) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = ff8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = ff8Var.c1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    rga.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, ff8Var.C1.getSendMonoForumPeerId(), ff8Var.C1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                ff8Var.C1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                ff8Var.U(z5);
            }
        }
    }

    @Override
    public final void M0() {
        this.a.C1.V();
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return this.a.A0();
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        ff8 ff8Var = this.a;
        TL_stories.StoryItem storyItem = ff8Var.p1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = ff8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = ff8Var.c1;
            tr3 tr3Var = rga.J;
            new Thread(new nea(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ff8Var.U(z3);
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }
}
