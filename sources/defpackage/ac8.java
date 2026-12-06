package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ac8 implements v22 {
    public final dd8 a;

    public ac8(dd8 dd8Var) {
        this.a = dd8Var;
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        dd8 dd8Var = this.a;
        if (dd8Var.j0.n0 && (storyItem = dd8Var.o1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || dd8Var.i2.p1.getSelectedPhotos().isEmpty())) {
                j51 j51Var = dd8Var.i2;
                if (j51Var != null) {
                    j51Var.Y(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                dd8Var.i2.W(true);
            }
            HashMap<Object, Object> selectedPhotos = dd8Var.i2.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = dd8Var.i2.p1.getSelectedPhotosOrder();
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
                            ct6 ct6Var = (ct6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = ct6Var.b;
                            if (!z8 && (str2 = ct6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = ct6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = ct6Var.c;
                            obj.f = ct6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = ct6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = ct6Var.n;
                            obj.j = ct6Var.r;
                            obj.h = ct6Var.x;
                            obj.k = ct6Var.s;
                            obj.r = ct6Var.L;
                            obj.t = vea.h(ct6Var.a);
                            obj.u = ct6Var.M;
                            arrayList.add(obj);
                            ct6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((uea) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = dd8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = dd8Var.b1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    vea.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, dd8Var.B1.getSendMonoForumPeerId(), dd8Var.B1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                dd8Var.B1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                dd8Var.U(z5);
            }
        }
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void e0() {
        this.a.B1.V();
    }

    @Override
    public final void n(p1 p1Var) {
        yt7.f(this.a.c2).d(p1Var);
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        dd8 dd8Var = this.a;
        TL_stories.StoryItem storyItem = dd8Var.o1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = dd8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = dd8Var.b1;
            ar3 ar3Var = vea.J;
            new Thread(new sca(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            dd8Var.U(z3);
        }
    }

    @Override
    public final boolean x() {
        return this.a.A0();
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void h0(Object obj) {
    }

    @Override
    public final void y0(TLRPC.User user) {
    }
}
