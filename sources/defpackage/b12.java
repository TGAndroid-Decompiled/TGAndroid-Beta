package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class b12 implements o32 {
    public final byte a;
    public final Object b;

    public b12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void E() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s12 s12Var = (s12) obj;
                o32 o32Var = s12Var.b1;
                if (o32Var != null) {
                    o32Var.E();
                    return;
                }
                e eVar = s12Var.n1;
                if (eVar instanceof o32) {
                    ((o32) eVar).E();
                    return;
                } else if (eVar instanceof x68) {
                    x68 x68Var = (x68) eVar;
                    try {
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                        intent.setType("*/*");
                        x68Var.startActivityForResult(intent, 21);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                } else {
                    return;
                }
            default:
                try {
                    Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                    intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                    intent2.setType("*/*");
                    e eVar2 = ((xb8) obj).n0.f;
                    if (eVar2.getParentActivity() != null) {
                        eVar2.getParentActivity().startActivityForResult(intent2, 21);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final void Z() {
        switch (this.a) {
            case 0:
                ((s12) this.b).J0(true);
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        l5 accountInstance;
        byte b = this.a;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                s12 s12Var = (s12) obj;
                o32 o32Var = s12Var.b1;
                if (o32Var != null) {
                    o32Var.l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
                    return;
                }
                e eVar = s12Var.n1;
                if (eVar instanceof o32) {
                    ((o32) eVar).l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
                    return;
                } else if (eVar instanceof x68) {
                    x68 x68Var = (x68) eVar;
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ?? obj2 = new Object();
                        obj2.c = (String) arrayList.get(i2);
                        arrayList4.add(obj2);
                    }
                    x68Var.R1(arrayList4);
                    return;
                } else {
                    return;
                }
            default:
                xb8 xb8Var = (xb8) obj;
                e0d e0dVar = xb8Var.s1.a;
                if (e0dVar != null && !(e0dVar instanceof h0d)) {
                    accountInstance = xb8Var.getAccountInstance();
                    hba.U(i, xb8Var.f1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, e0dVar, str, null, arrayList, arrayList, null, null, null, null, z, false);
                    if (j2 <= 0) {
                        z3 = true;
                    }
                    xb8Var.U(z3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        switch (this.a) {
            case 0:
                s12 s12Var = (s12) this.b;
                o32 o32Var = s12Var.b1;
                if (o32Var != null) {
                    o32Var.o(arrayList, z, i, j);
                    return;
                }
                e eVar = s12Var.n1;
                if (eVar instanceof wu1) {
                    ((wu1) eVar).o(arrayList, z, i, j);
                    return;
                } else if (eVar instanceof x68) {
                    ((x68) eVar).R1(arrayList);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    private final void b() {
    }

    private final void a(ArrayList arrayList, boolean z, int i, long j) {
    }
}
