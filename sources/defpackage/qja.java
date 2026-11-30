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
import org.telegram.tgnet.tl.TL_bots;
public final class qja implements fd, hgc, ssb, tsb, noa, OnFailureListener, pgc, Vector.TLDeserializer {
    public final byte a;

    public static ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class f() {
        return ShortcutManager.class;
    }

    public static void h(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void j(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void k(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void a(int i, View view) {
        ((d1b) view).setColor(i);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return poa.j(recyclerView);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 20:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final int e(View view) {
        return ((d1b) view).y;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 5:
                if (num.intValue() == 0) {
                    return xd6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return xd6.M0(2131748551, null);
                    }
                    return xd6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView i(View view) {
        return ((e3b) view).a;
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        jl9.d(recyclerView);
    }

    @Override
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 0:
                idVar.dismiss();
                return;
            case 7:
                sya.h2(new nbc(6, null));
                return;
            default:
                idVar.dismiss();
                return;
        }
    }

    public qja(byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }
}
