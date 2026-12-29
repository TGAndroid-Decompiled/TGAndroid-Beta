package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class sag extends Fragment implements fa6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final so8 a = new so8();

    @Override
    public final void a(String str, ba6 ba6Var) {
        this.a.a(str, ba6Var);
    }

    @Override
    public final ba6 b(Class cls, String str) {
        return (ba6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (ba6 ba6Var : ((Map) this.a.b).values()) {
            ba6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (ba6 ba6Var : ((Map) this.a.b).values()) {
            ba6Var.onActivityResult(i, i2, intent);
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
        so8 so8Var = this.a;
        so8Var.a = (byte) 5;
        for (ba6 ba6Var : ((Map) so8Var.b).values()) {
            ba6Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        so8 so8Var = this.a;
        so8Var.a = (byte) 3;
        for (ba6 ba6Var : ((Map) so8Var.b).values()) {
            ba6Var.onResume();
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
        so8 so8Var = this.a;
        so8Var.a = (byte) 2;
        for (ba6 ba6Var : ((Map) so8Var.b).values()) {
            ba6Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        so8 so8Var = this.a;
        so8Var.a = (byte) 4;
        for (ba6 ba6Var : ((Map) so8Var.b).values()) {
            ba6Var.onStop();
        }
    }
}
