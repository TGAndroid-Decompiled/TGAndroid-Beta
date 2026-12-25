package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class hl8 implements s42 {
    public final jm8 a;

    public hl8(jm8 jm8Var) {
        this.a = jm8Var;
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        boolean z5;
        boolean z6;
        k5 accountInstance;
        int i4;
        String str;
        String str2;
        jm8 jm8Var = this.a;
        if (jm8Var.n0.q0 && (storyItem = jm8Var.s1.a) != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            if (i != 8 && i != 7 && (i != 4 || jm8Var.m2.s1.getSelectedPhotos().isEmpty())) {
                d71 d71Var = jm8Var.m2;
                if (d71Var != null) {
                    d71Var.X(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                jm8Var.m2.V(true);
            }
            HashMap<Object, Object> selectedPhotos = jm8Var.m2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = jm8Var.m2.s1.getSelectedPhotosOrder();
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
                            l17 l17Var = (l17) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = l17Var.b;
                            if (!z8 && (str2 = l17Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = l17Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = l17Var.c;
                            obj.f = l17Var.g;
                            obj.o = z8;
                            CharSequence charSequence = l17Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = l17Var.n;
                            obj.j = l17Var.r;
                            obj.h = l17Var.x;
                            obj.k = l17Var.s;
                            obj.r = l17Var.L;
                            obj.t = epa.h(l17Var.a);
                            obj.u = l17Var.M;
                            arrayList.add(obj);
                            l17Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((dpa) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    accountInstance = jm8Var.getAccountInstance();
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = jm8Var.f1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    epa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, jm8Var.F1.getSendMonoForumPeerId(), jm8Var.F1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                jm8Var.F1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                jm8Var.U(z5);
            }
        }
    }

    @Override
    public final boolean K() {
        return this.a.A0();
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final void j0() {
        this.a.F1.W();
    }

    @Override
    public final void u(o1 o1Var) {
        v28.f(this.a.g2).d(o1Var);
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        Editable editable2;
        boolean z3;
        jm8 jm8Var = this.a;
        TL_stories.StoryItem storyItem = jm8Var.s1.a;
        if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            accountInstance = jm8Var.getAccountInstance();
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = jm8Var.f1;
            nv3 nv3Var = epa.M;
            new Thread(new bna(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            jm8Var.U(z3);
        }
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void A0(TLRPC.User user) {
    }

    @Override
    public final void x0(Object obj) {
    }
}
