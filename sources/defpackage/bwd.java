package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class bwd extends Fragment implements ig6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final ou8 a = new ou8();

    @Override
    public final void a(String str, eg6 eg6Var) {
        this.a.a(str, eg6Var);
    }

    @Override
    public final eg6 b(Class cls, String str) {
        return (eg6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (eg6 eg6Var : ((Map) this.a.b).values()) {
            eg6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (eg6 eg6Var : ((Map) this.a.b).values()) {
            eg6Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        ou8 ou8Var = this.a;
        ou8Var.a = (byte) 5;
        for (eg6 eg6Var : ((Map) ou8Var.b).values()) {
            eg6Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ou8 ou8Var = this.a;
        ou8Var.a = (byte) 3;
        for (eg6 eg6Var : ((Map) ou8Var.b).values()) {
            eg6Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        ou8 ou8Var = this.a;
        ou8Var.a = (byte) 2;
        for (eg6 eg6Var : ((Map) ou8Var.b).values()) {
            eg6Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        ou8 ou8Var = this.a;
        ou8Var.a = (byte) 4;
        for (eg6 eg6Var : ((Map) ou8Var.b).values()) {
            eg6Var.onStop();
        }
    }
}
