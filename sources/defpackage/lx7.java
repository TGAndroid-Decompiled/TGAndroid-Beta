package defpackage;

import android.media.SoundPool;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class lx7 implements Runnable {
    public final byte a;
    public final xx7 b;

    public lx7(xx7 xx7Var, byte b) {
        this.a = b;
        this.b = xx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xx7 xx7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = xx7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    xa7 xa7Var = (xa7) arrayList.get(i);
                    long E0 = xa7.E0(xa7Var.k);
                    TLRPC.Message message = xa7Var.k;
                    if ((!message.mentioned || !(message.action instanceof pdc)) && !fj3.B(E0) && (xa7Var.k.peer_id.channel_id == 0 || xa7Var.M4())) {
                        arrayList2.add(0, xa7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !nm.r2(false) && !fna.A) {
                    nm.h3(new nx7(xx7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    xx7.p0.b(xx7Var.h0, null);
                    xx7Var.Z(true);
                    return;
                }
                xx7Var.R();
                return;
            case 2:
                xx7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - xx7Var.a0) > 100) {
                        xx7Var.a0 = SystemClock.elapsedRealtime();
                        if (xx7Var.b0 == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            xx7Var.b0 = soundPool;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                                @Override
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (r1) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e) {
                                                    tg4.g(e, true);
                                                    return;
                                                }
                                            }
                                            return;
                                        default:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e2) {
                                                    tg4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = xx7Var.d0;
                        if (i3 == 0 && !xx7Var.f0) {
                            xx7Var.f0 = true;
                            i3 = xx7Var.b0.load(a.b, 2131624215, 1);
                            xx7Var.d0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                xx7Var.b0.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                tg4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 4:
                xx7Var.Z(false);
                return;
            case 5:
                xx7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (xx7Var.b0 == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            xx7Var.b0 = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                                @Override
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (r1) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e3) {
                                                    tg4.g(e3, true);
                                                    return;
                                                }
                                            }
                                            return;
                                        default:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e22) {
                                                    tg4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = xx7Var.c0;
                        if (i5 == 0 && !xx7Var.e0) {
                            xx7Var.e0 = true;
                            i5 = xx7Var.b0.load(a.b, 2131624212, 1);
                            xx7Var.c0 = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                xx7Var.b0.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                tg4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                xo6 xo6Var = xx7Var.c;
                ArrayList arrayList3 = xx7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    xa7 xa7Var2 = (xa7) arrayList3.get(i7);
                    if (xa7Var2 != null && xa7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) xo6Var.f(xa7.E0(xa7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(xa7Var2.j1());
                            if (sparseArray.size() <= 0) {
                                xo6Var.l(xa7.E0(xa7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                xl7 messagesStorage = xx7Var.getMessagesStorage();
                messagesStorage.a.b(new lj7(messagesStorage, (byte) 18));
                if (z) {
                    xx7Var.Z(false);
                    return;
                }
                return;
            case 7:
                xx7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = xx7Var.H;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                xx7Var.I.b();
                xl7 messagesStorage2 = xx7Var.getMessagesStorage();
                messagesStorage2.a.b(new lj7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    xx7Var.Z(false);
                    return;
                }
                return;
            case 9:
                xo6 xo6Var2 = xx7Var.h;
                xx7.p0.b(xx7Var.h0, null);
                xx7Var.n.b();
                for (int i8 = 0; i8 < xo6Var2.m(); i8++) {
                    xx7.p0.b(((Integer) xo6Var2.n(i8)).intValue(), null);
                }
                xo6Var2.b();
                return;
            case 10:
                xx7Var.S(xx7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = xx7Var.H;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    wx7 wx7Var = (wx7) arrayList5.get(i9);
                    Iterator it = wx7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (wx7Var.c.isEmpty()) {
                            xl7 messagesStorage3 = xx7Var.getMessagesStorage();
                            messagesStorage3.a.b(new wk7(messagesStorage3, wx7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            xl7 messagesStorage4 = xx7Var.getMessagesStorage();
                            messagesStorage4.a.b(new yj7(messagesStorage4, wx7Var, (byte) 12));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    xx7Var.Z(false);
                }
                xx7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = xx7Var.Z;
                ArrayList arrayList6 = xx7Var.b;
                if (y21.a) {
                    tg4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    xx7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    tg4.g(e5, true);
                    return;
                }
            default:
                xx7Var.getNotificationCenter().a(xx7Var, 145);
                return;
        }
    }
}
