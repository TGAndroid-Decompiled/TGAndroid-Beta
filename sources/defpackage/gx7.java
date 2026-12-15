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
public final class gx7 implements Runnable {
    public final byte a;
    public final sx7 b;

    public gx7(sx7 sx7Var, byte b) {
        this.a = b;
        this.b = sx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sx7 sx7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = sx7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    db7 db7Var = (db7) arrayList.get(i);
                    long B0 = db7.B0(db7Var.k);
                    TLRPC.Message message = db7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !si3.B(B0) && (db7Var.k.peer_id.channel_id == 0 || db7Var.B4())) {
                        arrayList2.add(0, db7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !bm.q2(false) && !joa.B) {
                    bm.f3(new ix7(sx7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    sx7.m0.b(sx7Var.e0, null);
                    sx7Var.Z(true);
                    return;
                }
                sx7Var.R();
                return;
            case 2:
                sx7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - sx7Var.X) > 100) {
                        sx7Var.X = SystemClock.elapsedRealtime();
                        if (sx7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            sx7Var.Y = soundPool;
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
                                                    cg4.g(e, true);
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
                                                    cg4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = sx7Var.a0;
                        if (i3 == 0 && !sx7Var.c0) {
                            sx7Var.c0 = true;
                            i3 = sx7Var.Y.load(a.b, 2131624201, 1);
                            sx7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                sx7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                cg4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 4:
                sx7Var.Z(false);
                return;
            case 5:
                sx7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (sx7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            sx7Var.Y = soundPool2;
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
                                                    cg4.g(e3, true);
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
                                                    cg4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = sx7Var.Z;
                        if (i5 == 0 && !sx7Var.b0) {
                            sx7Var.b0 = true;
                            i5 = sx7Var.Y.load(a.b, 2131624198, 1);
                            sx7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                sx7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                cg4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                wo6 wo6Var = sx7Var.c;
                ArrayList arrayList3 = sx7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    db7 db7Var2 = (db7) arrayList3.get(i7);
                    if (db7Var2 != null && db7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) wo6Var.f(db7.B0(db7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(db7Var2.f1());
                            if (sparseArray.size() <= 0) {
                                wo6Var.l(db7.B0(db7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                cm7 messagesStorage = sx7Var.getMessagesStorage();
                messagesStorage.a.b(new ak7(messagesStorage, (byte) 18));
                if (z) {
                    sx7Var.Z(false);
                    return;
                }
                return;
            case 7:
                sx7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = sx7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                sx7Var.F.b();
                cm7 messagesStorage2 = sx7Var.getMessagesStorage();
                messagesStorage2.a.b(new ak7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    sx7Var.Z(false);
                    return;
                }
                return;
            case 9:
                wo6 wo6Var2 = sx7Var.h;
                sx7.m0.b(sx7Var.e0, null);
                sx7Var.n.b();
                for (int i8 = 0; i8 < wo6Var2.m(); i8++) {
                    sx7.m0.b(((Integer) wo6Var2.n(i8)).intValue(), null);
                }
                wo6Var2.b();
                return;
            case 10:
                sx7Var.S(sx7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = sx7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    rx7 rx7Var = (rx7) arrayList5.get(i9);
                    Iterator it = rx7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (rx7Var.c.isEmpty()) {
                            cm7 messagesStorage3 = sx7Var.getMessagesStorage();
                            messagesStorage3.a.b(new el7(messagesStorage3, rx7Var.a, (byte) 1));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            cm7 messagesStorage4 = sx7Var.getMessagesStorage();
                            messagesStorage4.a.b(new il7(messagesStorage4, rx7Var, (byte) 2));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    sx7Var.Z(false);
                }
                sx7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = sx7Var.W;
                ArrayList arrayList6 = sx7Var.b;
                if (o21.a) {
                    cg4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    sx7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    cg4.g(e5, true);
                    return;
                }
            default:
                sx7Var.getNotificationCenter().a(sx7Var, 145);
                return;
        }
    }
}
