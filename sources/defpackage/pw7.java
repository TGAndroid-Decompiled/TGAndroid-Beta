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
public final class pw7 implements Runnable {
    public final byte a;
    public final cx7 b;

    public pw7(cx7 cx7Var, byte b) {
        this.a = b;
        this.b = cx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cx7 cx7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = cx7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    pa7 pa7Var = (pa7) arrayList.get(i);
                    long B0 = pa7.B0(pa7Var.k);
                    TLRPC.Message message = pa7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !gi3.B(B0) && (pa7Var.k.peer_id.channel_id == 0 || pa7Var.A4())) {
                        arrayList2.add(0, pa7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !bm.q2(false) && !bna.B) {
                    bm.f3(new rw7(cx7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    cx7.m0.b(cx7Var.e0, null);
                    cx7Var.Z(true);
                    return;
                }
                cx7Var.R();
                return;
            case 2:
                cx7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - cx7Var.X) > 100) {
                        cx7Var.X = SystemClock.elapsedRealtime();
                        if (cx7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            cx7Var.Y = soundPool;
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
                                                    mf4.g(e, true);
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
                                                    mf4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = cx7Var.a0;
                        if (i3 == 0 && !cx7Var.c0) {
                            cx7Var.c0 = true;
                            i3 = cx7Var.Y.load(a.b, 2131624201, 1);
                            cx7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                cx7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                mf4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 4:
                cx7Var.Z(false);
                return;
            case 5:
                cx7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (cx7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            cx7Var.Y = soundPool2;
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
                                                    mf4.g(e3, true);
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
                                                    mf4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = cx7Var.Z;
                        if (i5 == 0 && !cx7Var.b0) {
                            cx7Var.b0 = true;
                            i5 = cx7Var.Y.load(a.b, 2131624198, 1);
                            cx7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                cx7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                mf4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        mf4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                wn6 wn6Var = cx7Var.c;
                ArrayList arrayList3 = cx7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    pa7 pa7Var2 = (pa7) arrayList3.get(i7);
                    if (pa7Var2 != null && pa7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) wn6Var.f(pa7.B0(pa7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(pa7Var2.f1());
                            if (sparseArray.size() <= 0) {
                                wn6Var.l(pa7.B0(pa7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                ml7 messagesStorage = cx7Var.getMessagesStorage();
                messagesStorage.a.b(new jj7(messagesStorage, (byte) 17));
                if (z) {
                    cx7Var.Z(false);
                    return;
                }
                return;
            case 7:
                cx7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = cx7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                cx7Var.F.b();
                ml7 messagesStorage2 = cx7Var.getMessagesStorage();
                messagesStorage2.a.b(new jj7(messagesStorage2, (byte) 16));
                if (!isEmpty) {
                    cx7Var.Z(false);
                    return;
                }
                return;
            case 9:
                wn6 wn6Var2 = cx7Var.h;
                cx7.m0.b(cx7Var.e0, null);
                cx7Var.n.b();
                for (int i8 = 0; i8 < wn6Var2.m(); i8++) {
                    cx7.m0.b(((Integer) wn6Var2.n(i8)).intValue(), null);
                }
                wn6Var2.b();
                return;
            case 10:
                cx7Var.S(cx7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = cx7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    bx7 bx7Var = (bx7) arrayList5.get(i9);
                    Iterator it = bx7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (bx7Var.c.isEmpty()) {
                            ml7 messagesStorage3 = cx7Var.getMessagesStorage();
                            messagesStorage3.a.b(new nk7(messagesStorage3, bx7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            ml7 messagesStorage4 = cx7Var.getMessagesStorage();
                            messagesStorage4.a.b(new sk7(messagesStorage4, bx7Var, (byte) 2));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    cx7Var.Z(false);
                }
                cx7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = cx7Var.W;
                ArrayList arrayList6 = cx7Var.b;
                if (o21.a) {
                    mf4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    cx7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    mf4.g(e5, true);
                    return;
                }
            default:
                cx7Var.getNotificationCenter().a(cx7Var, 145);
                return;
        }
    }
}
