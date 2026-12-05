package defpackage;

import android.content.pm.ShortcutManager;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class rla implements nd, zjc, gwb, hwb, rra, OnFailureListener, hkc, Vector.TLDeserializer {
    public final byte a;

    public static ShortcutManager a(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class d() {
        return ShortcutManager.class;
    }

    public static String i() {
        return Build.SOC_MODEL;
    }

    public static void j(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void k(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void l(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return tra.j(recyclerView);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 24:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void e(int i, View view) {
        ((n4b) view).setColor(i);
    }

    @Override
    public final int f(View view) {
        return ((n4b) view).y;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 9:
                if (num.intValue() == 0) {
                    return ag6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return ag6.M0(2131748548, null);
                    }
                    return ag6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView h(View view) {
        return ((q6b) view).a;
    }

    @Override
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 1:
                return;
            case 2:
                qdVar.dismiss();
                return;
            case 3:
                qdVar.dismiss();
                return;
            case 4:
                qdVar.dismiss();
                return;
            case 11:
                d2b.b2(new efc(6, null));
                return;
            default:
                qdVar.dismiss();
                return;
        }
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        io9.d(recyclerView);
    }

    public rla(byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void m(qd qdVar, int i) {
    }
}
