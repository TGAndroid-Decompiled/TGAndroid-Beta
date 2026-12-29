package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class fk7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public fk7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        cn7 cn7Var = (cn7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (bn7 bn7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(bn7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                Locale locale = Locale.US;
                long j = bn7Var.a;
                long j2 = bn7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                cn7Var.p(e, true);
            }
        }
    }

    private final void b() {
        Context context = (Context) this.c;
        wx2 wx2Var = (wx2) ((gl) this.b).b;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    int type = activeNetworkInfo.getType();
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 4 && type != 5) {
                                if (type != 6) {
                                    i = type != 9 ? 8 : 7;
                                }
                                i = 5;
                            }
                        }
                        i = 2;
                    }
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                            i = 3;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            i = 4;
                            break;
                        case 13:
                            i = 5;
                            break;
                        case 16:
                        case 19:
                        default:
                            i = 6;
                            break;
                        case 18:
                            i = 2;
                            break;
                        case 20:
                            if (Build.VERSION.SDK_INT >= 29) {
                                i = 9;
                                break;
                            }
                            break;
                    }
                } else {
                    i = 1;
                }
            } catch (SecurityException unused) {
            }
        }
        if (Build.VERSION.SDK_INT >= 31 && i == 5) {
            vz.i(context, wx2Var);
        } else {
            wx2Var.i(i);
        }
    }

    private final void c() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("sms:+" + ((String) this.c)));
        intent.putExtra("sms_body", fj6.a0(null, null, 2131748758, "https://telegram.org/dl"));
        ((qt7) this.b).getContext().startActivity(intent);
    }

    private final void d() {
        ((xu7) this.b).m1((TLObject) this.c);
    }

    private final void e() {
        int[] iArr = (int[]) this.c;
        xu7 xu7Var = (xu7) ((WeakReference) this.b).get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && xu7Var != null) {
            tu7 tu7Var = xu7Var.b[0];
            if (!xu7Var.h) {
                boolean z = tu7Var.E;
                ArrayList arrayList = tu7Var.a;
                if (z) {
                    boolean z2 = tu7Var.t;
                    if (z2 && tu7Var.y) {
                        tu7Var.A = true;
                        tu7Var.x = true;
                    } else if (!tu7Var.u) {
                        tu7Var.B = z2;
                    } else {
                        xu7Var.B1();
                        int size = arrayList.size() - 1;
                        while (size >= 0 && (!(arrayList.get(size) instanceof dc7) || !tu7Var.g.contains(xu7.M1(((dc7) arrayList.get(size)).k)))) {
                            size--;
                        }
                        HashSet hashSet = new HashSet();
                        for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                            if (arrayList.get(size2) instanceof dc7) {
                                hashSet.add(xu7.N1(tu7Var, size2));
                            } else {
                                arrayList.remove(size2);
                            }
                        }
                        zu7 o0 = xu7Var.o0(0);
                        if (o0 != null) {
                            ArrayList arrayList2 = o0.d;
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < arrayList2.size()) {
                                yu7 yu7Var = (yu7) arrayList2.get(i2);
                                if (hashSet.contains(yu7Var.i)) {
                                    int i4 = i2 - 1;
                                    arrayList2.remove(i2);
                                    yu7Var.i = null;
                                    if (!yu7Var.k && !yu7Var.j) {
                                        o0.c.add(i3, yu7Var);
                                        i2 = i4;
                                        i3++;
                                    } else {
                                        i2 = i4;
                                    }
                                }
                                i2++;
                            }
                        }
                        tu7Var.v = false;
                        tu7Var.w = false;
                        tu7Var.A = false;
                        xu7Var.z0(0);
                        xu7Var.h2(true);
                        xu7Var.Q1(0);
                        if (tu7Var.t) {
                            tu7Var.B = true;
                            xu7Var.g2(tu7Var);
                            return;
                        }
                        xu7Var.y1(0, false);
                    }
                }
            }
        }
    }

    private final void f() {
        ((xu7) this.b).g1((su7) this.c);
    }

    private final void g() {
        v41.b0((e) this.b).Q(2131624127, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void h() {
        ov7 ov7Var = (ov7) this.b;
        ov7Var.a();
        f21.r(ov7Var.a.getContext(), Uri.parse(((msb) this.c).url), true, false);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk7.run():void");
    }
}
