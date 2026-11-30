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
public final class qq7 implements Runnable {
    public final byte a;
    public final dr7 b;

    public qq7(dr7 dr7Var, byte b) {
        this.a = b;
        this.b = dr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dr7 dr7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = dr7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    y57 y57Var = (y57) arrayList.get(i);
                    long B0 = y57.B0(y57Var.k);
                    TLRPC.Message message = y57Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !fg3.B(B0) && (y57Var.k.peer_id.channel_id == 0 || y57Var.z4())) {
                        arrayList2.add(0, y57Var);
                    }
                }
                if (!arrayList2.isEmpty() && !gl.o2(false) && !kha.B) {
                    gl.d3(new sq7(dr7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    dr7.m0.b(dr7Var.e0, null);
                    dr7Var.Z(true);
                    return;
                }
                dr7Var.R();
                return;
            case 2:
                dr7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - dr7Var.X) > 100) {
                        dr7Var.X = SystemClock.elapsedRealtime();
                        if (dr7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            dr7Var.Y = soundPool;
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
                                                    yc4.g(e, true);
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
                                                    yc4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = dr7Var.a0;
                        if (i3 == 0 && !dr7Var.c0) {
                            dr7Var.c0 = true;
                            i3 = dr7Var.Y.load(a.b, 2131624200, 1);
                            dr7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                dr7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                yc4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 4:
                dr7Var.Z(false);
                return;
            case 5:
                dr7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (dr7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            dr7Var.Y = soundPool2;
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
                                                    yc4.g(e3, true);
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
                                                    yc4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = dr7Var.Z;
                        if (i5 == 0 && !dr7Var.b0) {
                            dr7Var.b0 = true;
                            i5 = dr7Var.Y.load(a.b, 2131624197, 1);
                            dr7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                dr7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                yc4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        yc4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                ej6 ej6Var = dr7Var.c;
                ArrayList arrayList3 = dr7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    y57 y57Var2 = (y57) arrayList3.get(i7);
                    if (y57Var2 != null && y57Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) ej6Var.f(y57.B0(y57Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(y57Var2.e1());
                            if (sparseArray.size() <= 0) {
                                ej6Var.l(y57.B0(y57Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                rg7 messagesStorage = dr7Var.getMessagesStorage();
                messagesStorage.a.c(new pe7(messagesStorage, (byte) 16));
                if (z) {
                    dr7Var.Z(false);
                    return;
                }
                return;
            case 7:
                dr7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = dr7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                dr7Var.F.b();
                rg7 messagesStorage2 = dr7Var.getMessagesStorage();
                messagesStorage2.a.c(new pe7(messagesStorage2, (byte) 15));
                if (!isEmpty) {
                    dr7Var.Z(false);
                    return;
                }
                return;
            case 9:
                ej6 ej6Var2 = dr7Var.h;
                dr7.m0.b(dr7Var.e0, null);
                dr7Var.n.b();
                for (int i8 = 0; i8 < ej6Var2.m(); i8++) {
                    dr7.m0.b(((Integer) ej6Var2.n(i8)).intValue(), null);
                }
                ej6Var2.b();
                return;
            case 10:
                dr7Var.S(dr7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = dr7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    cr7 cr7Var = (cr7) arrayList5.get(i9);
                    Iterator it = cr7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (cr7Var.c.isEmpty()) {
                            rg7 messagesStorage3 = dr7Var.getMessagesStorage();
                            messagesStorage3.a.c(new tf7(messagesStorage3, cr7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            rg7 messagesStorage4 = dr7Var.getMessagesStorage();
                            messagesStorage4.a.c(new aa7(messagesStorage4, cr7Var, (byte) 24));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    dr7Var.Z(false);
                }
                dr7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = dr7Var.W;
                ArrayList arrayList6 = dr7Var.b;
                if (g11.a) {
                    yc4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    dr7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    yc4.g(e5, true);
                    return;
                }
            default:
                dr7Var.getNotificationCenter().a(dr7Var, 143);
                return;
        }
    }
}
