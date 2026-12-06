package defpackage;

import android.content.pm.ShortcutManager;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class dma implements td, gkc, nwb, owb, esa, OnFailureListener, okc, Vector.TLDeserializer {
    public final byte a;

    public static ShortcutManager a(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class d() {
        return ShortcutManager.class;
    }

    public static void i(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void j(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void k(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return gsa.j(recyclerView);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 23:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void e(int i, View view) {
        ((w4b) view).setColor(i);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 8:
                if (num.intValue() == 0) {
                    return fg6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return fg6.M0(2131748549, null);
                    }
                    return fg6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView g(View view) {
        return ((z6b) view).a;
    }

    @Override
    public final int h(View view) {
        return ((w4b) view).y;
    }

    @Override
    public final void o(RecyclerView recyclerView) {
        to9.d(recyclerView);
    }

    @Override
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                wdVar.dismiss();
                return;
            case 2:
                wdVar.dismiss();
                return;
            case 3:
                wdVar.dismiss();
                return;
            case 10:
                m2b.b2(new lfc(6, null));
                return;
            default:
                wdVar.dismiss();
                return;
        }
    }

    public dma(byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void l(wd wdVar, int i) {
    }
}
