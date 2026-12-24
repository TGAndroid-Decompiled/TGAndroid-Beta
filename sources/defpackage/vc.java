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
public final class vc implements Runnable {
    public final byte a;

    public vc(byte b) {
        this.a = b;
    }

    @Override
    public final void run() {
        np3[] k0;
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
                bm.r(qm.w);
                try {
                    if (qm.r != null) {
                        for (int i3 = 0; i3 < qm.r.size(); i3++) {
                            LongSparseArray longSparseArray = (LongSparseArray) qm.r.valueAt(i3);
                            int i4 = 0;
                            while (i4 < longSparseArray.size()) {
                                if (!((qm) longSparseArray.valueAt(i4)).a) {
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
                    boolean z = l21.a;
                    return;
                }
            case 3:
                int i5 = AppStartReceiver.a;
                hqa.s();
                if (hqa.q.length() > 0) {
                    hqa.v = true;
                    hqa.z();
                }
                a.w();
                return;
            case 4:
                Utilities.e.b(new vc((byte) 7));
                return;
            case 5:
                boolean z2 = zf4.j;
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
                zf4.d("ANR thread dump\n".concat(sb.toString()));
                zf4.j();
                zf4.c(false);
                return;
            case 6:
                a.w();
                return;
            case 7:
                z.d(a.b);
                Context context = a.b;
                ExecutorService executorService = DictationLid.a;
                if (context != null) {
                    for (np3 np3Var : DictationAsr.k0()) {
                        if (DictationAsr.N(np3Var) && DictationAsr.V(np3Var)) {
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
                if (l21.a) {
                    a.k();
                    zf4.b("No valid Google Play Services APK found.");
                }
                hqa.g = "__NO_GOOGLE_PLAY_SERVICES__";
                a.k();
                PushListenerController.sendRegistrationToServer(2, null);
                return;
            case 9:
                kq kqVar = nl0.B;
                if (kqVar != null) {
                    ArrayList arrayList = null;
                    while (i < nl0.y) {
                        if (((Bitmap[]) kqVar.d)[i] != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(((Bitmap[]) kqVar.d)[i]);
                        }
                        ((Bitmap[]) kqVar.d)[i] = null;
                        ((cv5[]) kqVar.c)[i] = null;
                        i++;
                    }
                    if (arrayList != null) {
                        Utilities.e.b(new nf(arrayList, (byte) 3));
                    }
                    nl0.B = null;
                    return;
                }
                return;
            case 10:
                return;
            case 11:
                Utilities.e.b(new vc((byte) 13));
                return;
            case 12:
                ArrayList arrayList2 = new ArrayList();
                LongSparseArray longSparseArray2 = new LongSparseArray();
                try {
                    File file = new File(uf4.B(4), "webhistory.dat");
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
                    zf4.g(e, true);
                }
                bm.g3(new d40(arrayList2, longSparseArray2, (byte) 29));
                return;
            case 13:
                try {
                    File file2 = new File(uf4.B(4), "webhistory.dat");
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    long size = g8e.c.size();
                    SerializedData serializedData2 = new SerializedData(true);
                    serializedData2.writeInt64(size);
                    ArrayList arrayList3 = g8e.c;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((t11) obj2).serializeToStream(serializedData2);
                    }
                    SerializedData serializedData3 = new SerializedData(serializedData2.length());
                    serializedData3.writeInt64(size);
                    ArrayList arrayList4 = g8e.c;
                    int size3 = arrayList4.size();
                    while (i < size3) {
                        Object obj3 = arrayList4.get(i);
                        i++;
                        ((t11) obj3).serializeToStream(serializedData3);
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(serializedData3.toByteArray());
                        fileOutputStream.close();
                        return;
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        return;
                    }
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 14:
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity != null && !launchActivity.isFinishing()) {
                    Intent intent = new Intent("android.intent.action.VIEW_DOWNLOADS");
                    intent.setFlags(268468224);
                    LaunchActivity.L1.startActivity(intent);
                    return;
                }
                return;
            case 15:
                e R = LaunchActivity.R();
                if (R != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", znc.h(R.getCurrentAccount()).e());
                    R.presentFragment(new zv1(bundle));
                    return;
                }
                return;
            case 16:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", znc.h(R2.getCurrentAccount()).e());
                    bundle2.putInt("chatMode", 1);
                    R2.presentFragment(new zv1(bundle2));
                    return;
                }
                return;
            case 17:
                rf9.b(true);
                return;
            case 18:
                xw7 e4 = xw7.e();
                Boolean bool = Boolean.TRUE;
                e4.k(273, Boolean.FALSE, bool, bool);
                return;
            case 19:
                int i7 = ChatActivityEnterView.V7;
                return;
            case 20:
                MediaController.y().A0(0, 0, false, false);
                return;
            case 21:
                MediaController.y().A0(0, 0, false, false);
                return;
            case 22:
                xw7.e().k(102, 512);
                return;
            case 23:
                PhotoViewer.s0().C(false, false);
                return;
            case 24:
                PhotoViewer.s0().C(false, false);
                return;
            case 25:
                ConnectionsManager.lambda$onProxyError$19();
                return;
            case 26:
                break;
            case 27:
                return;
            case 28:
                ydb.z0();
                return;
            default:
                return;
        }
        while (i < 4) {
            if (znc.h(i).o()) {
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
                Utilities.e.b(new ex2(yx2.r(i), (byte) 3));
            }
            i++;
        }
    }

    public vc(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
