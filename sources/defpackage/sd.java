package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.LongSparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.AppStartReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.utils.twidget.z;
public final class sd implements Runnable {
    public final byte a;

    public sd(byte b) {
        this.a = b;
    }

    @Override
    public final void run() {
        xp3[] k0;
        int i = 0;
        switch (this.a) {
            case 0:
                int i2 = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                e T = LaunchActivity.T();
                if (T != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    T.showAsSheet(new PremiumPreviewFragment(0, "schedule_repeat"), obj);
                    return;
                }
                return;
            case 2:
                nm.r(cn.w);
                try {
                    if (cn.r != null) {
                        for (int i3 = 0; i3 < cn.r.size(); i3++) {
                            LongSparseArray longSparseArray = (LongSparseArray) cn.r.valueAt(i3);
                            int i4 = 0;
                            while (i4 < longSparseArray.size()) {
                                if (!((cn) longSparseArray.valueAt(i4)).a) {
                                    longSparseArray.removeAt(i4);
                                    i4--;
                                }
                                i4++;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    boolean z = y21.a;
                    return;
                }
            case 3:
                int i5 = AppStartReceiver.a;
                fna.s();
                if (fna.q.length() > 0) {
                    fna.v = true;
                    fna.z();
                }
                a.w();
                return;
            case 4:
                Utilities.e.b(new sd((byte) 7));
                return;
            case 5:
                boolean z2 = tg4.j;
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                    StackTraceElement[] value = entry.getValue();
                    sb.append("Thread: ");
                    sb.append(entry.getKey().getName());
                    sb.append("\n");
                    for (StackTraceElement stackTraceElement : value) {
                        sb.append("\tat ");
                        sb.append(stackTraceElement);
                        sb.append("\n");
                    }
                    sb.append("\n\n");
                }
                tg4.d("ANR thread dump\n".concat(sb.toString()));
                tg4.j();
                tg4.c(false);
                return;
            case 6:
                a.w();
                return;
            case 7:
                z.d(a.b);
                Context context = a.b;
                ExecutorService executorService = DictationLid.a;
                if (context != null) {
                    for (xp3 xp3Var : DictationAsr.k0()) {
                        if (DictationAsr.N(xp3Var) && DictationAsr.V(xp3Var)) {
                            DictationLid.a(context, true, false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 8:
                if (((b) a.k()).hasServices()) {
                    ((b) a.k()).onRequestPushToken();
                    return;
                }
                if (y21.a) {
                    a.k();
                    tg4.b("No valid Google Play Services APK found.");
                }
                fna.g = "__NO_GOOGLE_PLAY_SERVICES__";
                a.k();
                PushListenerController.sendRegistrationToServer(2, null);
                return;
            case 9:
                wq wqVar = fm0.B;
                if (wqVar != null) {
                    ArrayList arrayList = null;
                    while (i < fm0.y) {
                        if (((Bitmap[]) wqVar.d)[i] != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(((Bitmap[]) wqVar.d)[i]);
                        }
                        ((Bitmap[]) wqVar.d)[i] = null;
                        ((vu5[]) wqVar.c)[i] = null;
                        i++;
                    }
                    if (arrayList != null) {
                        Utilities.e.b(new kg(arrayList, (byte) 3));
                    }
                    fm0.B = null;
                    return;
                }
                return;
            case 10:
                return;
            case 11:
                Utilities.e.b(new sd((byte) 13));
                return;
            case 12:
                ArrayList arrayList2 = new ArrayList();
                LongSparseArray longSparseArray2 = new LongSparseArray();
                try {
                    File file = new File(og4.B(4), "webhistory.dat");
                    if (file.exists()) {
                        SerializedData serializedData = new SerializedData(file);
                        long readInt64 = serializedData.readInt64(true);
                        for (long j = 0; j < readInt64; j++) {
                            ?? tLObject = new TLObject();
                            tLObject.readParams(serializedData, true);
                            arrayList2.add(tLObject);
                            longSparseArray2.put(tLObject.a, tLObject);
                        }
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                nm.h3(new z11(arrayList2, longSparseArray2, (byte) 1));
                return;
            case 13:
                try {
                    File file2 = new File(og4.B(4), "webhistory.dat");
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    long size = vsg.c.size();
                    SerializedData serializedData2 = new SerializedData(true);
                    serializedData2.writeInt64(size);
                    ArrayList arrayList3 = vsg.c;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((f21) obj2).serializeToStream(serializedData2);
                    }
                    SerializedData serializedData3 = new SerializedData(serializedData2.length());
                    serializedData3.writeInt64(size);
                    ArrayList arrayList4 = vsg.c;
                    int size3 = arrayList4.size();
                    while (i < size3) {
                        Object obj3 = arrayList4.get(i);
                        i++;
                        ((f21) obj3).serializeToStream(serializedData3);
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(serializedData3.toByteArray());
                        fileOutputStream.close();
                        return;
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                        return;
                    }
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 14:
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && !launchActivity.isFinishing()) {
                    Intent intent = new Intent("android.intent.action.VIEW_DOWNLOADS");
                    intent.setFlags(268468224);
                    LaunchActivity.N1.startActivity(intent);
                    return;
                }
                return;
            case 15:
                e R = LaunchActivity.R();
                if (R != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", b6f.h(R.getCurrentAccount()).e());
                    R.presentFragment(new yv1(bundle));
                    return;
                }
                return;
            case 16:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", b6f.h(R2.getCurrentAccount()).e());
                    bundle2.putInt("chatMode", 1);
                    R2.presentFragment(new yv1(bundle2));
                    return;
                }
                return;
            case 17:
                ed9.b(true);
                return;
            case 18:
                yv7 e4 = yv7.e();
                Boolean bool = Boolean.TRUE;
                e4.k(274, Boolean.FALSE, bool, bool);
                return;
            case 19:
                float f = ChatActivityEnterView.s9;
                return;
            case 20:
                MediaController.x().A0(0, 0, false, false);
                return;
            case 21:
                MediaController.x().A0(0, 0, false, false);
                return;
            case 22:
                yv7.e().k(102, 512);
                return;
            case 23:
                PhotoViewer.s0().A(false, false);
                return;
            case 24:
                PhotoViewer.s0().A(false, false);
                return;
            case 25:
                break;
            case 26:
                return;
            case 27:
                gab.z0();
                return;
            case 28:
                return;
            default:
                xp3[] xp3VarArr = DictationAsr.a;
                ArrayList arrayList5 = new ArrayList(DictationAsr.h);
                int size4 = arrayList5.size();
                while (i < size4) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    ((Runnable) obj4).run();
                }
                return;
        }
        while (i < 4) {
            if (b6f.h(i).o()) {
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
                Utilities.e.b(new mw2(hx2.r(i), (byte) 3));
            }
            i++;
        }
    }

    public sd(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
