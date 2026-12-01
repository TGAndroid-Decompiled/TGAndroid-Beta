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
public final class ct7 implements Runnable {
    public final byte a;
    public final pt7 b;

    public ct7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = pt7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    z77 z77Var = (z77) arrayList.get(i);
                    long B0 = z77.B0(z77Var.k);
                    TLRPC.Message message = z77Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !bh3.B(B0) && (z77Var.k.peer_id.channel_id == 0 || z77Var.z4())) {
                        arrayList2.add(0, z77Var);
                    }
                }
                if (!arrayList2.isEmpty() && !gl.o2(false) && !wja.B) {
                    gl.d3(new et7(pt7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    pt7.m0.b(pt7Var.e0, null);
                    pt7Var.Z(true);
                    return;
                }
                pt7Var.R();
                return;
            case 2:
                pt7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - pt7Var.X) > 100) {
                        pt7Var.X = SystemClock.elapsedRealtime();
                        if (pt7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            pt7Var.Y = soundPool;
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
                                                    zd4.g(e, true);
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
                                                    zd4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = pt7Var.a0;
                        if (i3 == 0 && !pt7Var.c0) {
                            pt7Var.c0 = true;
                            i3 = pt7Var.Y.load(a.b, 2131624200, 1);
                            pt7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                pt7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                zd4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 4:
                pt7Var.Z(false);
                return;
            case 5:
                pt7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (pt7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            pt7Var.Y = soundPool2;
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
                                                    zd4.g(e3, true);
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
                                                    zd4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = pt7Var.Z;
                        if (i5 == 0 && !pt7Var.b0) {
                            pt7Var.b0 = true;
                            i5 = pt7Var.Y.load(a.b, 2131624197, 1);
                            pt7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                pt7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                zd4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        zd4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                fl6 fl6Var = pt7Var.c;
                ArrayList arrayList3 = pt7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    z77 z77Var2 = (z77) arrayList3.get(i7);
                    if (z77Var2 != null && z77Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) fl6Var.f(z77.B0(z77Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(z77Var2.e1());
                            if (sparseArray.size() <= 0) {
                                fl6Var.l(z77.B0(z77Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                vi7 messagesStorage = pt7Var.getMessagesStorage();
                messagesStorage.a.c(new rg7(messagesStorage, (byte) 16));
                if (z) {
                    pt7Var.Z(false);
                    return;
                }
                return;
            case 7:
                pt7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = pt7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                pt7Var.F.b();
                vi7 messagesStorage2 = pt7Var.getMessagesStorage();
                messagesStorage2.a.c(new rg7(messagesStorage2, (byte) 15));
                if (!isEmpty) {
                    pt7Var.Z(false);
                    return;
                }
                return;
            case 9:
                fl6 fl6Var2 = pt7Var.h;
                pt7.m0.b(pt7Var.e0, null);
                pt7Var.n.b();
                for (int i8 = 0; i8 < fl6Var2.m(); i8++) {
                    pt7.m0.b(((Integer) fl6Var2.n(i8)).intValue(), null);
                }
                fl6Var2.b();
                return;
            case 10:
                pt7Var.S(pt7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = pt7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    ot7 ot7Var = (ot7) arrayList5.get(i9);
                    Iterator it = ot7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (ot7Var.c.isEmpty()) {
                            vi7 messagesStorage3 = pt7Var.getMessagesStorage();
                            messagesStorage3.a.c(new wh7(messagesStorage3, ot7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            vi7 messagesStorage4 = pt7Var.getMessagesStorage();
                            messagesStorage4.a.c(new dc7(messagesStorage4, ot7Var, (byte) 25));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    pt7Var.Z(false);
                }
                pt7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = pt7Var.W;
                ArrayList arrayList6 = pt7Var.b;
                if (r11.a) {
                    zd4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    pt7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    zd4.g(e5, true);
                    return;
                }
            default:
                pt7Var.getNotificationCenter().a(pt7Var, 143);
                return;
        }
    }
}
