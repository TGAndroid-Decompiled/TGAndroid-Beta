package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class vk8 implements x32 {
    public final xl8 a;

    public vk8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override
    public final boolean F() {
        return this.a.A0();
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        xl8 xl8Var = this.a;
        if (xl8Var.n0.q0 && (storyItem = xl8Var.s1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || xl8Var.m2.s1.getSelectedPhotos().isEmpty())) {
                f61 f61Var = xl8Var.m2;
                if (f61Var != null) {
                    f61Var.X(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                xl8Var.m2.V(true);
            }
            HashMap<Object, Object> selectedPhotos = xl8Var.m2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = xl8Var.m2.s1.getSelectedPhotosOrder();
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
                            p07 p07Var = (p07) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = p07Var.b;
                            if (!z8 && (str2 = p07Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = p07Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = p07Var.c;
                            obj.f = p07Var.g;
                            obj.o = z8;
                            CharSequence charSequence = p07Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = p07Var.n;
                            obj.j = p07Var.r;
                            obj.h = p07Var.x;
                            obj.k = p07Var.s;
                            obj.r = p07Var.L;
                            obj.t = noa.h(p07Var.a);
                            obj.u = p07Var.M;
                            arrayList.add(obj);
                            p07Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((moa) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = xl8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = xl8Var.f1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    noa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, xl8Var.F1.getSendMonoForumPeerId(), xl8Var.F1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                xl8Var.F1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                xl8Var.U(z5);
            }
        }
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final void s0() {
        this.a.F1.V();
    }

    @Override
    public final void u(o1 o1Var) {
        v18.f(this.a.g2).d(o1Var);
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        xl8 xl8Var = this.a;
        TL_stories.StoryItem storyItem = xl8Var.s1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = xl8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = xl8Var.f1;
            iu3 iu3Var = noa.M;
            new Thread(new kma(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            xl8Var.U(z3);
        }
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void C0(TLRPC.User user) {
    }

    @Override
    public final void w0(Object obj) {
    }
}
