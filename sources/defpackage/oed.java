package defpackage;

import android.content.res.AssetManager;
import android.os.Parcel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.utils.twidget.WidgetEngineService;
public final class oed implements OnCompleteListener, ftb, pk9 {
    public final byte a;
    public final Object b;

    public oed(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final InputStream a(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ZipFile zipFile = (ZipFile) obj;
                String str2 = WidgetEngineService.b;
                ZipEntry entry = zipFile.getEntry("assets/WidgetSandbox/".concat(str));
                if (entry != null) {
                    return zipFile.getInputStream(entry);
                }
                throw new FileNotFoundException(str);
            default:
                String str3 = WidgetEngineService.b;
                return ((AssetManager) obj).open("WidgetSandbox/".concat(str));
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ojd ojdVar = (ojd) obj;
        ojdVar.getClass();
        bkd bkdVar = new bkd((TaskCompletionSource) obj2);
        ip ipVar = new ip(new ls2(-1, -1, 0, true), false);
        ipVar.c = false;
        vjd vjdVar = (vjd) ((zjd) ojdVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = wid.a;
        obtain.writeStrongBinder(bkdVar);
        obtain.writeInt(1);
        ((sjd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            vjdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final Object n() {
        xcd xcdVar = (xcd) this.b;
        for (cc0 cc0Var : (Iterable) ((w2a) xcdVar.b).d(new d0a((byte) 18))) {
            ((ue3) xcdVar.c).D(cc0Var, 1, false);
        }
        return null;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((rhd) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }
}
