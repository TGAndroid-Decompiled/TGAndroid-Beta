package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class t78 implements m22 {
    public final x88 a;

    public t78(x88 x88Var) {
        this.a = x88Var;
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
        x88 x88Var = this.a;
        if (x88Var.z0.n0 && (storyItem = x88Var.E1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || x88Var.y2.d2.getSelectedPhotos().isEmpty())) {
                f51 f51Var = x88Var.y2;
                if (f51Var != null) {
                    f51Var.I(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                x88Var.y2.a(true);
            }
            HashMap<Object, Object> selectedPhotos = x88Var.y2.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = x88Var.y2.d2.getSelectedPhotosOrder();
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
                            lq6 lq6Var = (lq6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = lq6Var.b;
                            if (!z8 && (str2 = lq6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = lq6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = lq6Var.c;
                            obj.f = lq6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = lq6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = lq6Var.n;
                            obj.j = lq6Var.r;
                            obj.h = lq6Var.x;
                            obj.k = lq6Var.s;
                            obj.r = lq6Var.L;
                            obj.t = jaa.h(lq6Var.a);
                            obj.u = lq6Var.M;
                            arrayList.add(obj);
                            lq6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((iaa) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = x88Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = x88Var.r1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    jaa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, x88Var.R1.getSendMonoForumPeerId(), x88Var.R1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                x88Var.R1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                x88Var.a0(z5);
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
    public final void c1(vr0 vr0Var) {
        op7.f(this.a.s2).d(vr0Var);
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
        x88 x88Var = this.a;
        TL_stories.StoryItem storyItem = x88Var.E1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = x88Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = x88Var.r1;
            aq3 aq3Var = jaa.J;
            new Thread(new g8a(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            x88Var.a0(z3);
        }
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void v0(Object obj) {
    }
}
